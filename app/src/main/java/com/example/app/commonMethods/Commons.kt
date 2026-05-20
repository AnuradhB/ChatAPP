import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.FirebaseFirestore
import com.sayhio.app.model.Message
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class ChatViewModel : ViewModel() {

    private val db = FirebaseFirestore.getInstance()

    val currentUserId = "YOUR_CURRENT_UID" // 🔥 replace with FirebaseAuth UID

    // Navigation + Error
    private val _navigateToChat = MutableSharedFlow<String>()
    val navigateToChat = _navigateToChat.asSharedFlow()

    private val _error = MutableSharedFlow<String>()
    val error = _error.asSharedFlow()

    // 🔥 MAIN FUNCTION
    fun startChatWithPhone(phone: String, message: String) {
        viewModelScope.launch {

            val normalizedPhone = normalizePhone(phone)

            val otherUid = getUserIdFromPhone(normalizedPhone)

            if (otherUid == null) {
                _error.emit("User not found")
                return@launch
            }

            val chatId = generateChatId(currentUserId, otherUid)

            openOrCreateChat(chatId, currentUserId, otherUid)

            if (message.isNotEmpty()) {
                sendMessage(chatId, message, currentUserId)
            }

            _navigateToChat.emit(chatId)
        }
    }

    // 🔍 Get UID from phone
    private suspend fun getUserIdFromPhone(phone: String): String? {
        val result = db.collection("users")
            .whereEqualTo("phone", phone)
            .get()
            .await()

        return if (!result.isEmpty) {
            result.documents[0].id
        } else null
    }

    // 💬 Create chat if not exists
    private suspend fun openOrCreateChat(
        chatId: String,
        myUid: String,
        otherUid: String
    ) {
        val chatRef = db.collection("chats").document(chatId)

        val snapshot = chatRef.get().await()

        if (!snapshot.exists()) {
            val chatData = hashMapOf(
                "participants" to listOf(myUid, otherUid),
                "lastMessage" to "",
                "lastTimestamp" to System.currentTimeMillis()
            )
            chatRef.set(chatData).await()
        }
    }

    // 📤 Send message
    private suspend fun sendMessage(
        chatId: String,
        text: String,
        senderId: String
    ) {
        val msg = Message(
            senderId = senderId,
            text = text,
            timestamp = System.currentTimeMillis()
        )

        db.collection("chats")
            .document(chatId)
            .collection("messages")
            .add(msg)
            .await()

        // update last message
        db.collection("chats")
            .document(chatId)
            .update(
                mapOf(
                    "lastMessage" to text,
                    "lastTimestamp" to System.currentTimeMillis()
                )
            )
    }

    // 🔢 ChatId generator
    private fun generateChatId(uid1: String, uid2: String): String {
        return listOf(uid1, uid2)
            .sorted()
            .joinToString("_")
    }

    // 📱 Normalize phone
    private fun normalizePhone(phone: String): String {
        return phone.replace(" ", "").trim()
    }
}