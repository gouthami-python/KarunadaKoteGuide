package com.hrms.karunadakoteguide.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import com.hrms.karunadakoteguide.presentation.chat.AIHelper
import com.hrms.karunadakoteguide.presentation.chat.FortInfo

// Chat Model
data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val fortInfo: FortInfo? = null
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiChatScreen(
    onBack: () -> Unit
) {

    // 🎨 ROYAL COLORS
    val RoyalBrown = Color(0xFF4E342E)
    val DeepBrown = Color(0xFF3E2723)
    val RoyalGold = Color(0xFFD4AF37)
    val Cream = Color(0xFFFAF3E0)

    var message by remember { mutableStateOf("") }
    val messages = remember { mutableStateListOf<ChatMessage>() }
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    var isTyping by remember { mutableStateOf(false) }

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Karunada-Kote AI Guide",
                        color = RoyalGold,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DeepBrown
                ),
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = RoyalGold
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Cream)
                .padding(padding)
                .padding(12.dp)
        ) {

            // CHAT LIST
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {

                items(messages) { chat ->

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (chat.isUser)
                            Arrangement.End else Arrangement.Start
                    ) {

                        Card(
                            modifier = Modifier
                                .padding(6.dp)
                                .widthIn(max = 300.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (chat.isUser)
                                    RoyalBrown else Color.White
                            )
                        ) {

                            Column(modifier = Modifier.padding(12.dp)) {

                                Text(
                                    text = chat.text,
                                    color = if (chat.isUser)
                                        Color.White else DeepBrown
                                )

                                chat.fortInfo?.let { info ->

                                    Spacer(Modifier.height(8.dp))

                                    Text("🏰 History: ${info.history}",
                                        color = RoyalGold)

                                    Text("📍 Location: ${info.location}",
                                        color = DeepBrown)

                                    Text("🕒 Timings: ${info.timings}",
                                        color = DeepBrown)

                                    Text("💰 Entry Fee: ${info.entryFee}",
                                        color = DeepBrown)

                                    Text("🧭 Tips: ${info.tips}",
                                        color = DeepBrown)
                                }
                            }
                        }
                    }
                }

                if (isTyping) {
                    item {
                        Text(
                            "AI is preparing royal response...",
                            color = RoyalGold,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // INPUT AREA
            Row(modifier = Modifier.fillMaxWidth()) {

                TextField(
                    value = message,
                    onValueChange = { message = it },
                    modifier = Modifier.weight(1f),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    ),
                    placeholder = { Text("Ask about forts...") }
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {

                        val userText = message.trim()

                        if (userText.isNotBlank()) {

                            messages.add(ChatMessage(userText, true))
                            message = ""
                            isTyping = true

                            scope.launch {
                                AIHelper.getAIResponse(userText) { result ->

                                    isTyping = false

                                    val info =
                                        if (result.contains("History:") &&
                                            result.contains("Location:") &&
                                            result.contains("Tips:")
                                        ) {
                                            AIHelper.parseFortInfo(result)
                                        } else null

                                    messages.add(
                                        ChatMessage(
                                            text = AIHelper.cleanText(result),
                                            isUser = false,
                                            fortInfo = info
                                        )
                                    )
                                }
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RoyalGold
                    )
                ) {
                    Text("Send", color = DeepBrown, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}