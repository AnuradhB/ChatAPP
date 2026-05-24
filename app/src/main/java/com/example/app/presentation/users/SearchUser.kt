package com.example.app.presentation.users

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.app.presentation.users.model.User
import com.google.firebase.firestore.FirebaseFirestore
import com.sayhio.app.R
import com.sayhio.app.presentation.CommonTopBar
import com.sayhio.app.ui.theme.TODAYTheme

@Composable
fun SearchUser(
    onItemClick: (String) -> Unit,
    onBack: () -> Unit
) {
    var search by remember { mutableStateOf("") }
    var users by remember { mutableStateOf<List<User>>(emptyList()) }
    val context = LocalContext.current


    val firestore = FirebaseFirestore.getInstance()



    Scaffold(
        topBar = {
            CommonTopBar(
                title = "Search User",
                showBack = true,
                onBackClick = { onBack() }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(12.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(20.dp)
                    )
                    .border(1.dp, color = Color.LightGray),
            ) {
                TextField(
                    value = search,
                    onValueChange = {
                        search = it


                        if (it.isNotEmpty()) {
                            firestore.collection("users")
                                .orderBy("name")
                                .startAt(it)
                                .endAt(it + "\uf8ff")
                                .get()
                                .addOnSuccessListener { result ->
                                    users = result.toObjects(User::class.java)
                                }
                        } else {
                            users = emptyList()
                        }

                    },
                    placeholder = { Text("Search...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = Color.White),
                    colors = TextFieldDefaults.colors(

                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,

                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )

            }
            Spacer(modifier = Modifier.size(10.dp))

            LazyColumn() {
                items(users.size) { index ->
                    UserListMethod(context,
                        user = users[index],
                        onItemClick = {
                            onItemClick(users[index].uid)
                        }
                    )                }

            }


        }
    }

}

@Composable
fun UserListMethod(context: Context, user: User, onItemClick: () -> Unit) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White // 👈 your color
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)

    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Row(modifier = Modifier, verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    modifier = Modifier.size(44.dp),
                    model = null,
                    placeholder = painterResource(R.drawable.profile_circle_svgrepo_com__1_),
                    contentDescription = ""
                )

                Text(
                    user.name,
                    modifier = Modifier
                        .padding(5.dp)
                        .weight(1f),
                    fontWeight = FontWeight.Medium,
                    fontSize = 18.sp
                )



                Box(
                    modifier = Modifier.background(
                        color = Color.DarkGray,
                        shape = RoundedCornerShape(20.dp)
                    ),
                ) {
                    Text(
                        modifier = Modifier
                            .padding(
                                start = 16.dp,
                                end = 16.dp,
                                top = 6.dp,
                                bottom = 6.dp
                            )
                            .clickable {
                                Toast.makeText(context, "Under Progress", Toast.LENGTH_SHORT).show()
//                                onItemClick()

                            },

                        text = "Send",
                        fontSize = 14.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center
                    )
                }


            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSearchUser() {
    TODAYTheme {
        SearchUser(onBack = {}, onItemClick = {})
    }

}