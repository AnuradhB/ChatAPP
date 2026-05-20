package com.example.app.commonMethods
import android.app.Activity
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.app.presentation.DataReg
import com.google.firebase.FirebaseException
import com.google.firebase.auth.*
import java.util.concurrent.TimeUnit

class AuthViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()
    var verificationId: String? = null

    fun sendOtp(
        phone: String,
        activity: Activity,
        onCodeSent: () -> Unit,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {


        val formattedPhone = if (phone.startsWith("+")) phone else "+91$phone"
        Log.i( "sendOtpPhone:",formattedPhone)
        val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

            override fun onVerificationCompleted(credential: PhoneAuthCredential) {
                auth.signInWithCredential(credential)
                    .addOnCompleteListener {
                        if (it.isSuccessful) {
                            onSuccess()
                            println("Auto login success")
                        }
                    }
            }

            override fun onVerificationFailed(e: FirebaseException) {
                onError(e.message ?: "Verification failed")
            }


            override fun onCodeSent(
                verificationId: String,
                token: PhoneAuthProvider.ForceResendingToken
            ) {
                this@AuthViewModel.verificationId = verificationId
                onCodeSent()
            }
        }

        val options = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber(formattedPhone)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)
            .build()

        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    fun verifyOtp(
        otp: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val vid = verificationId

        if (vid.isNullOrEmpty()) {
            onError("Verification ID missing")
            return
        }

        val credential = PhoneAuthProvider.getCredential(vid, otp)

        auth.signInWithCredential(credential)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onSuccess()
                } else {
                    onError(task.exception?.message ?: "Login failed")
                }
            }
    }


    var userData by mutableStateOf<DataReg?>(null)
        private set

    fun setUser(data: DataReg) {
        userData = data
    }
}