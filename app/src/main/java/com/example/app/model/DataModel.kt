package com.sayhio.app.model

data class User(
    val userId: String = "",
    val name: String = "",
    val phone: String = "",
    val profileImage: String = ""
)

data class Message(
    val senderId: String = "",
    val text: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

data class Chat(
    val chatId: String = "",
    val participants: List<String> = emptyList(),
    val lastMessage: String = "",
    val lastMessageTime: Long = 0L
)