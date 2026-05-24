package com.sayhio.app.presentation

import android.util.Log
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.app.commonMethods.AuthViewModel
import com.example.app.commonMethods.UserPreferences
import com.sayhio.app.ui.theme.TODAYTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun OtpScreen(

    viewModel: AuthViewModel = viewModel(),

    onBack: () -> Unit,

    onOtpSuccess: () -> Unit

) {

    val context = LocalContext.current

    // OTP state
    val otpValues = remember {

        mutableStateListOf(
            "",
            "",
            "",
            "",
            "",
            ""
        )
    }

    // Focus Requesters
    val focusRequesters = List(6) {

        FocusRequester()
    }

    // Handle Back
    BackHandler {

        onBack()
    }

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

            horizontalAlignment = Alignment.CenterHorizontally,

            verticalArrangement = Arrangement.Center

        ) {

            Text(

                text = "Verification",

                style = MaterialTheme.typography.headlineMedium,

                fontWeight = FontWeight.Bold,

                fontSize = 38.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(

                text = "OTP sent to ${
                    viewModel.userData?.phone ?: ""
                }"
            )

            Spacer(modifier = Modifier.height(32.dp))

            // OTP BOXES
            Row(

                horizontalArrangement =
                    Arrangement.spacedBy(8.dp),

                verticalAlignment = Alignment.CenterVertically

            ) {

                otpValues.forEachIndexed { index, value ->

                    val focusRequester =
                        focusRequesters[index]

                    BasicTextField(

                        value = value,

                        onValueChange = { input ->

                            if (
                                input.length <= 1 &&
                                input.all { it.isDigit() }
                            ) {

                                otpValues[index] = input

                                // Move next
                                if (
                                    input.isNotEmpty() &&
                                    index < 5
                                ) {

                                    focusRequesters[index + 1]
                                        .requestFocus()
                                }
                            }
                        },

                        modifier = Modifier
                            .size(45.dp)

                            .border(
                                width = 1.dp,

                                color = MaterialTheme
                                    .colorScheme
                                    .primary
                            )

                            .focusRequester(focusRequester),

                        textStyle = TextStyle(

                            fontSize = 24.sp,

                            textAlign = TextAlign.Center
                        ),

                        keyboardOptions = KeyboardOptions(

                            keyboardType =
                                KeyboardType.Number
                        ),

                        singleLine = true,

                        decorationBox = { innerTextField ->

                            Box(

                                modifier = Modifier
                                    .fillMaxSize(),

                                contentAlignment =
                                    Alignment.Center

                            ) {

                                innerTextField()
                            }
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }

        // Resend
        Text("Resend")

        Spacer(modifier = Modifier.height(10.dp))

        // Verify Button
        Button(

            onClick = {

                val otp =
                    otpValues.joinToString("")

                if (otp.length == 6) {

                    viewModel.verifyOtp(

                        otp = otp,

                        onSuccess = {

                            Toast.makeText(
                                context,
                                "OTP Verified",
                                Toast.LENGTH_SHORT
                            ).show()

                            Log.i(
                                "OTP_VERIFY",
                                "OTP Verified Successfully"
                            )

                            val pref =
                                UserPreferences(context)
                            val user = viewModel.userData!!
                            CoroutineScope(Dispatchers.IO).launch {

                                pref.saveUser(user)
                            }
                            onOtpSuccess()
                        },

                        onError = {

                            Toast.makeText(
                                context,
                                it,
                                Toast.LENGTH_SHORT
                            ).show()

                            Log.e(
                                "OTP_VERIFY",
                                it
                            )
                        }
                    )

                } else {

                    Toast.makeText(
                        context,
                        "Enter Valid OTP",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)

        ) {

            Text("Verify OTP")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OtpPreview() {

    TODAYTheme {

        OtpScreen(

            onBack = {},

            onOtpSuccess = {}
        )
    }
}