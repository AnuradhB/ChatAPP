package com.example.app.commonMethods


import android.app.Activity
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.app.presentation.auth.DataReg
import com.google.firebase.FirebaseException
import java.util.concurrent.TimeUnit

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.google.firebase.firestore.FirebaseFirestore

class AuthViewModel : ViewModel() {

    // Firebase Auth
    private val auth = FirebaseAuth.getInstance()

    // Firestore
    private val firestore = FirebaseFirestore.getInstance()

    // OTP Verification ID
    var verificationId: String? = null

    // Resend Token
    var resendToken: PhoneAuthProvider.ForceResendingToken? = null

    // User Data
    var userData by mutableStateOf<DataReg?>(null)
        private set

    fun setUser(data: DataReg) {
        userData = data
    }

    // ---------------------------------------------------
    // SEND OTP
    // ---------------------------------------------------

    fun sendOtp(

        phone: String,

        activity: Activity,

        onCodeSent: () -> Unit,

        onSuccess: () -> Unit,

        onError: (String) -> Unit

    ) {

        val formattedPhone =
            if (phone.startsWith("+")) {
                phone
            } else {
                "+91$phone"
            }

        Log.i(
            "OTP_DEBUG",
            "Sending OTP to: $formattedPhone"
        )

        val callbacks =
            object :
                PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

                // Auto Verification
                override fun onVerificationCompleted(
                    credential: PhoneAuthCredential
                ) {

                    Log.i(
                        "OTP_DEBUG",
                        "Auto Verification Completed"
                    )

                    auth.signInWithCredential(credential)

                        .addOnCompleteListener { task ->

                            if (task.isSuccessful) {

                                Log.i(
                                    "OTP_DEBUG",
                                    "Auto Login Success"
                                )

                                onSuccess()

                            } else {

                                Log.e(
                                    "OTP_DEBUG",
                                    task.exception?.message
                                        ?: "Auto Login Failed"
                                )

                                onError(
                                    task.exception?.localizedMessage
                                        ?: "Auto Login Failed"
                                )
                            }
                        }
                }

                // Verification Failed
                override fun onVerificationFailed(
                    e: FirebaseException
                ) {

                    Log.e(
                        "OTP_DEBUG",
                        "Verification Failed",
                        e
                    )

                    onError(
                        e.localizedMessage
                            ?: "Verification Failed"
                    )
                }

                // OTP Sent
                override fun onCodeSent(

                    verificationId: String,

                    token: PhoneAuthProvider.ForceResendingToken

                ) {

                    super.onCodeSent(
                        verificationId,
                        token
                    )

                    this@AuthViewModel.verificationId =
                        verificationId

                    this@AuthViewModel.resendToken =
                        token

                    Log.i(
                        "OTP_DEBUG",
                        "OTP Sent Successfully"
                    )

                    onCodeSent()
                }
            }

        val options =

            PhoneAuthOptions.newBuilder(auth)

                .setPhoneNumber(formattedPhone)

                .setTimeout(
                    60L,
                    TimeUnit.SECONDS
                )

                .setActivity(activity)

                .setCallbacks(callbacks)

                .build()

        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    // ---------------------------------------------------
    // VERIFY OTP + SAVE USER
    // ---------------------------------------------------

    fun verifyOtp(

        otp: String,

        onSuccess: () -> Unit,

        onError: (String) -> Unit

    ) {

        val vid = verificationId

        if (vid.isNullOrEmpty()) {

            onError("Verification ID Missing")
            return
        }

        val credential =
            PhoneAuthProvider.getCredential(
                vid,
                otp
            )

        auth.signInWithCredential(credential)

            .addOnCompleteListener { task ->

                if (task.isSuccessful) {

                    val firebaseUser =
                        auth.currentUser

                    if (firebaseUser != null &&
                        userData != null
                    ) {

                        val uid = firebaseUser.uid

                        val userMap = hashMapOf(

                            "uid" to uid,

                            "name" to userData!!.name,

                            "phone" to userData!!.phone,
                            "email" to userData!!.email,

                            "password" to userData!!.password
                        )

                        firestore.collection("users")

                            .document(uid)

                            .set(userMap)

                            .addOnSuccessListener {

                                Log.i(
                                    "FIRESTORE",
                                    "User Saved Successfully"
                                )

                                onSuccess()
                            }

                            .addOnFailureListener {

                                Log.e(
                                    "FIRESTORE",
                                    it.message.toString()
                                )

                                onError(
                                    it.localizedMessage
                                        ?: "Firestore Error"
                                )
                            }

                    } else {

                        onError("User Data Missing")
                    }

                } else {

                    Log.e(
                        "OTP_VERIFY",
                        task.exception?.message.toString()
                    )

                    onError(
                        task.exception?.localizedMessage
                            ?: "OTP Verification Failed"
                    )
                }
            }
    }


    fun loginUser(

        input: String,

        password: String,

        onSuccess: (DataReg) -> Unit,

        onError: (String) -> Unit

    ) {

        firestore.collection("users")

            .get()

            .addOnSuccessListener { result ->

                var foundUser: DataReg? = null

                for (document in result.documents) {

                    val user =
                        document.toObject(
                            DataReg::class.java
                        )

                    if (

                        user != null &&

                        (
                                user.phone == input ||
                                        user.email == input
                                )

                        &&

                        user.password == password
                    ) {

                        foundUser = user
                        break
                    }
                }

                if (foundUser != null) {

                    onSuccess(foundUser)

                } else {

                    onError(
                        "Invalid Credentials"
                    )
                }
            }

            .addOnFailureListener {

                onError(
                    it.localizedMessage
                        ?: "Login Failed"
                )
            }
    }

}