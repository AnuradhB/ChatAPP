package com.sayhio.app.presentation

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sayhio.app.ui.theme.TODAYTheme

@Composable
fun LoginScreen(
    onLoginSuccess: (String) -> Unit
) {

    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // 👇 Centered content
        Column(
            modifier = Modifier
                .weight(1f) // ✅ only this
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "WELCOME",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                fontSize = 38.sp
            )

            Spacer(modifier = Modifier.height(60.dp))

            OutlinedTextField(
                value = phone,

                onValueChange = { input ->
                    // 👇 allow only digits
                    phone = input.filter { it.isDigit() }.take(10)
                },
                label = { Text("Phone Number")
                        },
                modifier = Modifier.fillMaxWidth(),
                textStyle = TextStyle(
                    fontSize = 20.sp // 👈 input text size

                ),

                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done

                )
            )

            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = password,

                onValueChange = { input ->
                    // 👇 allow only digits
                    password=input
                },
                label = { Text("Password")
                },
                modifier = Modifier.fillMaxWidth(),
                textStyle = TextStyle(
                    fontSize = 20.sp // 👈 input text size

                ),

                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done

                )
            )


//            OutlinedTextField(
//                value = password,
//                onValueChange = { passwoZASrd = it },
//                label = { Text("Password") },
//                visualTransformation = if (passwordVisible) {
//                    VisualTransformation.None
//                } else {
//                    PasswordVisualTransformation()
//                },
//                trailingIcon = {
//                    TextButton(onClick = {
//                        passwordVisible = !passwordVisible
//                    }) {
//                        Text(if (passwordVisible) "Hide" else "Show")
//                    }
//                },
//                modifier = Modifier.fillMaxWidth()
//            )
        }

        // 👇 Bottom fixed section
        Button(
            onClick = {
                if (phone.isNotEmpty()) {
                    onLoginSuccess(phone) // ✅ navigation trigger
                }else{
                    Toast.makeText(context, "The phone number field is required.", Toast.LENGTH_SHORT).show()
                }
            }, modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(16.dp))
//
//        TextButton(onClick = { }) {
//            Text("Don't have an account? Sign up")
//        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    TODAYTheme {
        LoginScreen(onLoginSuccess = {} // 👈 required for preview
        )
    }
}