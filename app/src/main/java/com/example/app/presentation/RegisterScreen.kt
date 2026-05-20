package com.example.app.presentation


import android.content.res.Configuration
import android.util.Log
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
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.app.commonMethods.AuthViewModel
import com.example.app.commonMethods.appTextColor
import com.google.firebase.auth.FirebaseAuth
import com.sayhio.app.Routes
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
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done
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
                        imeAction = ImeAction.Done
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
                        imeAction = ImeAction.Done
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
                        imeAction = ImeAction.Done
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
//                onClick = {
//
//
//                    if (name.isEmpty()) {
//                        Toast.makeText(
//                            context,
//                            "The name field is required.",
//                            Toast.LENGTH_SHORT
//                        ).show()
//                    } else
//                        if (phone.isEmpty()) {
//
//                            Toast.makeText(
//                                context,
//                                "The phone number field is required.",
//                                Toast.LENGTH_SHORT
//                            ).show()
//                        } else if (phone.length < 10) {
//
//                            Toast.makeText(
//                                context,
//                                "The phone number is not valid.",
//                                Toast.LENGTH_SHORT
//                            ).show()
//
//                        } else if (password.isEmpty()) {
//                            Toast.makeText(
//                                context,
//                                "The password field is required.",
//                                Toast.LENGTH_SHORT
//                            ).show()
//                        }  else if (confirmPassword.isEmpty()) {
//                            Toast.makeText(
//                                context,
//                                "The confirm password field is required.",
//                                Toast.LENGTH_SHORT
//                            ).show()
//                        }  else if (password!=confirmPassword) {
//                            Toast.makeText(
//                                context,
//                                "The password and confirm password should be same.",
//                                Toast.LENGTH_SHORT
//                            ).show()
//                        } else {
//
//                            Toast.makeText(
//                                context,
//                                "Invalid credentials.",
//                                Toast.LENGTH_SHORT
//                            ).show()
//                        }
//                },
                onClick = {
//    FirebaseAuth.getInstance().firebaseAuthSettings
//        .setAppVerificationDisabledForTesting(true)
//
//                    FirebaseAuth.getInstance().firebaseAuthSettings
//                        .forceRecaptchaFlowForTesting(false)
//                    activity?.let {
//                        viewModel.sendOtp(
//                            phone = "9653146155",
//                            activity = it,
//                            onCodeSent = {
//                                Log.i(
//                                    "RegisterScreen: ", "otp/$name/$phone/$password"
//                                )
//
//                                val data = DataReg(name, phone, password)
//
//                                viewModel.setUser(data)
//                            },
//                            onSuccess = {
//                                Toast.makeText(
//                                    context,
//                                    "Otp sent to your number",
//                                    Toast.LENGTH_SHORT
//                                ).show()
//                            },
//                            onError = {
//                                Log.e("OTP_ERROR", it)
//                                Toast.makeText(context, it, Toast.LENGTH_LONG).show()
//                            })
//                    }
//                    Log.d("TAG", "Send OTP clicked") // add this





                    val data = DataReg(name, phone, password)

                    viewModel.setUser(data)
                    onLoginSuccess(data)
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
                    modifier = Modifier.clickable{
                        onBack()
                    },
                    color= Color.Blue,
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
    var name: String,
    var phone: String,
    var password: String,
)