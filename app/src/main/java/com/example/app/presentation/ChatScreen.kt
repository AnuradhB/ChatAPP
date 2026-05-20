package com.sayhio.app.presentation


import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class Message(
    val text: String,
    val isMe: Boolean
)

@Composable
fun ChatScreen(
    name: String,
    onBack: () -> Unit
) {

    BackHandler { onBack() }

    var messageText by remember { mutableStateOf(TextFieldValue("")) }

    val messages = listOf(
        Message("Hi", false),
        Message("Hello!", true),
        Message("How are you?", false),
        Message("I'm good 😊", true)
    )
    Scaffold(
        topBar = {
            CommonTopBar(
                title = name,
                showBack = true,
                onBackClick = { onBack() }
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)

                .statusBarsPadding()
        ) {

//            // 🔹 TOP BAR
//            Row(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .background(MaterialTheme.colorScheme.primary)
//                    .padding(12.dp),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//
//                IconButton(onClick = {
//                    onBack
//                }) {
//                    Icon(
//                        painter = painterResource(R.drawable.back_arrow_direction_down_right_left_up_2_svgrepo_com),
//                        contentDescription = null,
//                        tint = Color.White
//                    )
//                }
//
//                Spacer(modifier = Modifier.width(12.dp))
//
////                Text(
////                    text = name,
////                    color = MaterialTheme.colorScheme.onPrimary,
////                    style = MaterialTheme.typography.titleMedium
////                )
//            }

            // 🔹 MESSAGES LIST
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(8.dp),
                reverseLayout = true
            ) {
                items(messages.reversed()) { msg ->
                    MessageBubble(msg)
                }
            }

            // 🔹 INPUT BOX
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                TextField(
                    value = messageText,
                    onValueChange = { messageText = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Type message") }
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(onClick = {
                    // TODO send message
                }) {
                    Text("Send")
                }
            }
        }
    }
}

@Composable
fun MessageBubble(message: Message) {

    val alignment = if (message.isMe) Alignment.End else Alignment.Start
    val bgColor = if (message.isMe)
        MaterialTheme.colorScheme.primary
    else
        MaterialTheme.colorScheme.surfaceVariant

    val textColor = if (message.isMe)
        MaterialTheme.colorScheme.onPrimary
    else
        MaterialTheme.colorScheme.onSurface

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isMe)
            Arrangement.End else Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .padding(4.dp)
                .background(bgColor, RoundedCornerShape(12.dp))
                .padding(10.dp)
        ) {
            Text(
                text = message.text,
                color = textColor
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChatScreenPreview() {
    ChatScreen(name = "Anjali", onBack = {})
}