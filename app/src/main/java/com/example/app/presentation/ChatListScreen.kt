package com.sayhio.app.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import android.app.ProgressDialog.show
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.sayhio.app.R
import com.sayhio.app.ui.theme.TODAYTheme

// 🔹 Data Model
data class ChatItem(
    val name: String,
    val message: String,
    val time: String,
    val unReadMsgCount: Int
)
@Composable
fun ChatListScreen(
    onChatClick: (String) -> Unit,
    onSettingsClick: () -> Unit
) {

    val chats = listOf(
        ChatItem("Rishu", "HI", "11:30 AM", 2),
        ChatItem("Anu", "Hello", "10:30 AM", 1),
        ChatItem("Rahul", "Hey how are you?", "10:30 AM", 1),
        ChatItem("Anjali", "Let's meet tomorrow", "9:15 AM", 11),
        ChatItem("Amit", "Ok done 👍", "Yesterday", 4),
        ChatItem("Priya", "Call me", "8:00 AM", 20)
    )

    // ✅ Correct state
    var showDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .statusBarsPadding()
            .fillMaxSize()
            .padding(12.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Chats",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
            )

            Spacer(modifier = Modifier.weight(1f))

            // ✅ FIX: Only change state
            IconButton(onClick = {
                showDialog = true
            }) {
                Icon(
                    painter = painterResource(R.drawable.outline_edit_24),
                    contentDescription = null,
                    modifier = Modifier.size(30.dp)
                )
            }

            IconButton(onClick = {
                onSettingsClick()
            }) {
                Icon(
                    painter = painterResource(R.drawable.setting_svgrepo_com),
                    contentDescription = null,
                    modifier = Modifier.size(30.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(chats) { chat ->
                ChatRow(
                    chat = chat,
                    onClick = { onChatClick(chat.name) }
                )
            }
        }
    }

    // ✅ FIX: Dialog OUTSIDE
    AddNumberDialog(
        show = showDialog,
        onDismiss = { showDialog = false },
        onStartChat = { phone ->
            onChatClick(phone)
        }
    )
}



@Composable
fun ChatRow(
    chat: ChatItem,
    onClick: () -> Unit
) {

    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.White // 👈 your color
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),

        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)

    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() }
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // 🔹 Avatar
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.primary,
                        shape = CircleShape
                    )
                    .clip(CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = chat.name.first().toString(),
                    style = MaterialTheme.typography.titleLarge
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // 🔹 Name + Message
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = chat.name,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = chat.message,
                    maxLines = 1,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Column(
                modifier = Modifier,
                horizontalAlignment = Alignment.End // 👈 moves content to right
            ) {
                // 🔹 Time
                Text(
                    text = chat.time,
                    style = MaterialTheme.typography.labelSmall
                )


                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(
                            color = MaterialTheme.colorScheme.primary,
                            shape = CircleShape // 👈 makes it round
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = chat.unReadMsgCount.toString(),
                        color = MaterialTheme.colorScheme.onPrimary,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.labelSmall
                    )
                }

            }

        }
    }
}
@Composable
fun AddNumberDialog(
    show: Boolean,
    onDismiss: () -> Unit,
    onStartChat: (String) -> Unit
) {
    if (!show) return

    var phone by remember { mutableStateOf("") }

    Dialog(onDismissRequest = { onDismiss() }) {

        Card(
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Start Chat",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Add Number",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
                TextField(
                    value = phone,
                    onValueChange = { phone = it },

                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Add Message",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )

//                Spacer(modifier = Modifier.height(10.dp))

                TextField(
                    value = phone,
                    onValueChange = { phone = it },

                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {

                    TextButton(onClick = { onDismiss() }) {
                        Text("Cancel")
                    }

                    Button(onClick = {
                        if (phone.isNotEmpty()) {
                            onStartChat(phone)
                            onDismiss()
                        }
                    }) {
                        Text("Chat")
                    }
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun ChatListPreview() {
    TODAYTheme {
        ChatListScreen(
            onChatClick = {}, onSettingsClick = {}
        )
    }
}