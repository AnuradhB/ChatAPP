package com.sayhio.app.presentation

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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sayhio.app.ui.theme.TODAYTheme

@Composable
fun OtpScreen(
    phone: String,
    onBack: () -> Unit,
    onOtpSuccess: () -> Unit

) {

    // OTP state (6 digits)
    val otpValues = remember { mutableStateListOf("", "", "", "") }
    val focusRequesters = List(4) { FocusRequester() }

    BackHandler {
        onBack() // 👈 system back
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
                .fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Verification",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                fontSize = 38.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            Text("OTP sent to $phone")

            Spacer(modifier = Modifier.height(32.dp))

            // 🔥 OTP Boxes Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                otpValues.forEachIndexed { index, value ->

                    val focusRequester = focusRequesters[index]

                    BasicTextField(
                        value = value,
                        onValueChange = { input ->
                            if (input.length <= 1 && input.all { it.isDigit() }) {
                                otpValues[index] = input

                                // move to next
                                if (input.isNotEmpty() && index < 3) {
                                    focusRequesters[index + 1].requestFocus()
                                }
                            }
                        },
                        modifier = Modifier
                            .size(50.dp)

                            .border(1.dp, MaterialTheme.colorScheme.primary)
                            .focusRequester(focusRequester),
                        textStyle = TextStyle(
                            fontSize = 24.sp, textAlign = TextAlign.Center // ✅ center text

                        ),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        singleLine = true,
                        // ⭐ THIS FIXES CENTERING
                        decorationBox = { innerTextField ->
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                innerTextField()
                            }
                        }
                    )

                }
            }

            Spacer(modifier = Modifier.height(32.dp))


        }
        // 🔥 Verify Button
        Button(
            onClick = {
                val otp = otpValues.joinToString("")
                if (otp.length == 4) {
                    onOtpSuccess()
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
        OtpScreen(phone = "", onBack = {},     onOtpSuccess = {} // ✅ correct lambda// 👈 required for preview


            )
    }
}