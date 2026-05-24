package com.sayhio.app.presentation

import android.content.res.Configuration
import android.util.Log
import android.widget.Toast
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
import com.example.app.commonMethods.UserPreferences
import com.example.app.commonMethods.appTextColor
import com.sayhio.app.ui.theme.TODAYTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    viewModel: AuthViewModel = viewModel(),

    onLoginSuccess: (String) -> Unit,
    onRegSuccess: (String) -> Unit
) {

    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val context = LocalContext.current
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

                // Phone Field
                OutlinedTextField(
                    value = phone,

                    onValueChange = { input ->
                        phone = input
                    },

                    label = {
                        Text(
                            text = "Email/Phone Number",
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
                        imeAction = ImeAction.Done
                    )
                )
            }

            Button(
                onClick = {
//
//                    if (phone.isNotEmpty() && password.isNotEmpty()) {
//
//                        onLoginSuccess(phone)
//
//                    } else
                    if (phone.isEmpty()) {

                        Toast.makeText(
                            context,
                            "The phone number field is required.",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else if (phone.length < 4) {

                        Toast.makeText(
                            context,
                            "The phone number is not valid.",
                            Toast.LENGTH_SHORT
                        ).show()

                    } else if (password.isEmpty()) {
                        Toast.makeText(
                            context,
                            "The password field is required.",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {

                        viewModel.loginUser(
                            input = phone,
                            password = password,
                            onSuccess = { user ->

                                Toast.makeText(
                                    context,
                                    "Login Success",
                                    Toast.LENGTH_SHORT
                                ).show()

                                Log.i(
                                    "LOGIN",
                                    user.phone
                                )

                                val pref =
                                    UserPreferences(context)

                                CoroutineScope(Dispatchers.IO).launch {

                                    pref.saveUser(user)
                                }
                                onLoginSuccess(phone)
                            },

                            onError = {

                                Toast.makeText(
                                    context,
                                    it,
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        )
//                        Toast.makeText(
//                            context,
//                            "Invalid credentials.",
//                            Toast.LENGTH_SHORT
//                        ).show()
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
                    text = "Login",
                    fontSize = 18.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Text(

                    text = "Create a new account",
                    fontSize = 18.sp
                )


                Text(
                    modifier = Modifier.clickable {
                        onRegSuccess("")
                    },
                    color = Color.Blue,
                    text = " Register",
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
fun LoginPreview() {

    TODAYTheme {

        LoginScreen(
            onLoginSuccess = {}, onRegSuccess = {}
        )
    }
}