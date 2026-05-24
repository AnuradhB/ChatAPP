package com.example.app.presentation.auth


import android.content.res.Configuration
import android.util.Log
import android.util.Patterns
import android.widget.Toast
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.app.commonMethods.AuthViewModel
import com.example.app.commonMethods.appTextColor
import com.google.firebase.auth.FirebaseAuth
import com.sayhio.app.ui.theme.TODAYTheme

@Composable
fun RegisterScreen(
    viewModel: AuthViewModel = viewModel(),
    onLoginSuccess: (DataReg) -> Unit,
    onBack: () -> Unit
) {
    var otpSent by remember { mutableStateOf(false) }
    var otp by remember { mutableStateOf("") }


    var message by remember { mutableStateOf("") }


    var referralBy by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    val context = LocalContext.current
    val activity = LocalActivity.current
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),

                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "WELCOME",
                    color = appTextColor(),
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    fontSize = 38.sp
                )

                Spacer(modifier = Modifier.height(60.dp))

                // Name Field
                OutlinedTextField(
                    value = name,

                    onValueChange = {
                        name = it
                    },

                    label = {
                        Text(
                            text = "Name",
                            color = appTextColor()
                        )
                    },

                    modifier = Modifier.fillMaxWidth(),

                    textStyle = TextStyle(
                        color = appTextColor(),
                        fontSize = 20.sp
                    ),

                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = appTextColor(),
                        unfocusedTextColor = appTextColor(),

                        focusedBorderColor = appTextColor(),
                        unfocusedBorderColor = appTextColor(),

                        focusedLabelColor = appTextColor(),
                        unfocusedLabelColor = appTextColor(),

                        cursorColor = appTextColor()
                    ),

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        imeAction = ImeAction.Next
                    )
                )


                Spacer(modifier = Modifier.height(16.dp))

                // Phone Field
                OutlinedTextField(
                    value = phone,

                    onValueChange = { input ->
                        phone = input.filter { it.isDigit() }.take(10)
                    },

                    label = {
                        Text(
                            text = "Phone Number",
                            color = appTextColor()
                        )
                    },

                    modifier = Modifier.fillMaxWidth(),

                    textStyle = TextStyle(
                        color = appTextColor(),
                        fontSize = 20.sp
                    ),

                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = appTextColor(),
                        unfocusedTextColor = appTextColor(),

                        focusedBorderColor = appTextColor(),
                        unfocusedBorderColor = appTextColor(),

                        focusedLabelColor = appTextColor(),
                        unfocusedLabelColor = appTextColor(),

                        cursorColor = appTextColor()
                    ),

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Next
                    )
                )


                Spacer(modifier = Modifier.height(16.dp))

                // email Field
                OutlinedTextField(
                    value = email,

                    onValueChange = { input ->
                        email =input
                    },

                    label = {
                        Text(
                            text = "Email",
                            color = appTextColor()
                        )
                    },

                    modifier = Modifier.fillMaxWidth(),

                    textStyle = TextStyle(
                        color = appTextColor(),
                        fontSize = 20.sp
                    ),

                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = appTextColor(),
                        unfocusedTextColor = appTextColor(),

                        focusedBorderColor = appTextColor(),
                        unfocusedBorderColor = appTextColor(),

                        focusedLabelColor = appTextColor(),
                        unfocusedLabelColor = appTextColor(),

                        cursorColor = appTextColor()
                    ),

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next
                    )
                )




                Spacer(modifier = Modifier.height(16.dp))

                // Password Field
                OutlinedTextField(
                    value = password,

                    onValueChange = {
                        password = it
                    },

                    label = {
                        Text(
                            text = "Password",
                            color = appTextColor()
                        )
                    },

                    modifier = Modifier.fillMaxWidth(),

                    textStyle = TextStyle(
                        color = appTextColor(),
                        fontSize = 20.sp
                    ),

                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = appTextColor(),
                        unfocusedTextColor = appTextColor(),

                        focusedBorderColor = appTextColor(),
                        unfocusedBorderColor = appTextColor(),

                        focusedLabelColor = appTextColor(),
                        unfocusedLabelColor = appTextColor(),

                        cursorColor = appTextColor()
                    ),

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Next
                    )
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Password Field
                OutlinedTextField(
                    value = confirmPassword,

                    onValueChange = {
                        confirmPassword = it
                    },

                    label = {
                        Text(
                            text = "Confirm Password",
                            color = appTextColor()
                        )
                    },

                    modifier = Modifier.fillMaxWidth(),

                    textStyle = TextStyle(
                        color = appTextColor(),
                        fontSize = 20.sp
                    ),

                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = appTextColor(),
                        unfocusedTextColor = appTextColor(),

                        focusedBorderColor = appTextColor(),
                        unfocusedBorderColor = appTextColor(),

                        focusedLabelColor = appTextColor(),
                        unfocusedLabelColor = appTextColor(),

                        cursorColor = appTextColor()
                    ),

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Next
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Password Field
                OutlinedTextField(
                    value = referralBy,

                    onValueChange = {
                        referralBy = it
                    },

                    label = {
                        Text(
                            text = "Referral name",
                            color = appTextColor()
                        )
                    },

                    modifier = Modifier.fillMaxWidth(),

                    textStyle = TextStyle(
                        color = appTextColor(),
                        fontSize = 20.sp
                    ),

                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = appTextColor(),
                        unfocusedTextColor = appTextColor(),

                        focusedBorderColor = appTextColor(),
                        unfocusedBorderColor = appTextColor(),

                        focusedLabelColor = appTextColor(),
                        unfocusedLabelColor = appTextColor(),

                        cursorColor = appTextColor()
                    ),

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done
                    )
                )
            }

            Button(
                onClick = {

                    when {

                        name.isBlank() -> {

                            Toast.makeText(
                                context,
                                "Name is required",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        name.length < 3 -> {

                            Toast.makeText(
                                context,
                                "Name must be at least 3 characters",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        phone.isBlank() -> {

                            Toast.makeText(
                                context,
                                "Phone number is required",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        phone.length != 10 -> {

                            Toast.makeText(
                                context,
                                "Enter valid 10 digit phone number",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        email.isBlank() -> {

                            Toast.makeText(
                                context,
                                "Email is required",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        !Patterns.EMAIL_ADDRESS
                            .matcher(email)
                            .matches() -> {

                            Toast.makeText(
                                context,
                                "Enter valid email",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        password.isBlank() -> {

                            Toast.makeText(
                                context,
                                "Password is required",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        password.length < 6 -> {

                            Toast.makeText(
                                context,
                                "Password must be at least 6 characters",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        confirmPassword.isBlank() -> {

                            Toast.makeText(
                                context,
                                "Confirm password is required",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        password != confirmPassword -> {

                            Toast.makeText(
                                context,
                                "Passwords do not match",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        else -> {

                            FirebaseAuth.getInstance()
                                .firebaseAuthSettings
                                .forceRecaptchaFlowForTesting(false)

                            activity?.let {

                                viewModel.sendOtp(

                                    phone = phone,

                                    activity = it,

                                    onCodeSent = {

                                        Log.i(
                                            "RegisterScreen",
                                            "OTP Sent"
                                        )

                                        val data = DataReg(
                                            name = name,
                                            email = email,
                                            phone = phone,
                                            password = password
                                        )

                                        viewModel.setUser(data)

                                        onLoginSuccess(data)
                                    },

                                    onSuccess = {

                                        Toast.makeText(
                                            context,
                                            "OTP sent successfully",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    },

                                    onError = {

                                        Log.e(
                                            "OTP_ERROR",
                                            it
                                        )

                                        Toast.makeText(
                                            context,
                                            it,
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                )
                            }
                        }
                    }

                },


                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),

                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White
                )
            ) {

                Text(
                    text = "Register",
                    fontSize = 18.sp
                )
            }
            Spacer(modifier = Modifier.height(10.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Text(

                    text = "Already have an account",
                    fontSize = 18.sp
                )


                Text(
                    modifier = Modifier.clickable {
                        onBack()
                    },
                    color = Color.Blue,
                    text = " Login",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )


            }






            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Preview(
    showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun RegisterScreenPreview() {

    TODAYTheme {

        RegisterScreen(
            onLoginSuccess = {}, onBack = {

            }
        )
    }
}


data class DataReg(
    var name: String="",
    var email: String="",
    var phone: String="",
    var password: String="",
    var uid: String=""
)