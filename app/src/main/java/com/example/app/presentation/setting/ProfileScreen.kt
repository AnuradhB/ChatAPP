package com.example.app.presentation.setting

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.app.commonMethods.UserPreferences
import com.example.app.presentation.auth.DataReg
import com.sayhio.app.R
import com.sayhio.app.presentation.CommonTopBar
import com.sayhio.app.ui.theme.TODAYTheme
import kotlinx.coroutines.flow.collectLatest

@Composable
fun ProfileScreen(
    onBack: () -> Unit,
    onSuccess: () -> Unit
) {
    val context = LocalContext.current
    var user by remember {

        mutableStateOf(
            DataReg()
        )
    }

    LaunchedEffect(Unit) {

        UserPreferences(context)
            .getUser
            .collectLatest {

                user = it
            }
    }

    Scaffold(topBar = {

        CommonTopBar(title = "", true, onBackClick = {
            onBack()
        })
    }) { padding ->

        // Your screen content
        Box(modifier = Modifier.padding(padding)) {
            Column(
                modifier = Modifier
                    .fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween
            ) {
                LaunchedEffect(Unit) {


                }

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),

                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {


                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(30.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(120.dp)
                                .fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {

                            // 🔹 Profile Image
                            AsyncImage(
                                model = "imageUrl",
                                contentDescription = null,
                                placeholder = painterResource(R.drawable.profile_circle_svgrepo_com__1_),
                                error = painterResource(R.drawable.profile_circle_svgrepo_com__1_),
                                modifier = Modifier
                                    .size(120.dp)
                                    .clip(CircleShape)
                            )

                            // 🔹 Edit Icon (Top End)
//                            IconButton(
//                                onClick = { /* open gallery */ },
//                                modifier = Modifier
//                                    .align(Alignment.BottomEnd) // 👈 position
//                                    .size(40.dp)
//
//                                    .background(Color.Gray, CircleShape)
//                            ) {
//                                Icon(
//                                    painter = painterResource(R.drawable.outline_edit_24),
//                                    contentDescription = "Edit",
//                                    tint = Color.Black,
//                                    modifier = Modifier.size(22.dp)
//                                )
//                            }
                        }


                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = user.name,
                        style = MaterialTheme.typography.labelLarge,
                        fontSize = 20.sp,
                        modifier = Modifier
                            .fillMaxWidth(),
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = user.email,
                        style = MaterialTheme.typography.labelLarge,
                        fontSize = 18.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(6.dp),
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )



                    Text(
                        text = user.phone,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {
                            onSuccess()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                    ) {
                        Text(
                            "Edit Profile", style = MaterialTheme.typography.labelLarge,
                            fontSize = 16.sp, modifier = Modifier.padding(6.dp)
                        )
                    }

                }


            }
        }


    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {

    TODAYTheme {
        ProfileScreen(onBack = {}, onSuccess = {})
    }
}