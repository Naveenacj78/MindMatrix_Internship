package com.example.parisara_cycle.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.parisara_cycle.ui.theme.PrimaryGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiAssistantScreen(navController: NavController) {
    var messageText by remember { mutableStateOf("") }
    val messages = remember {
        mutableStateListOf(
            AiMessage("Hello! I'm your Parisara-Cycle AI assistant. How can I help you today?", false)
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AI Cycling Assistant") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* Settings */ }) {
                        Icon(Icons.Default.AutoAwesome, tint = PrimaryGreen, contentDescription = null)
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                IconButton(onClick = { /* Voice Assistant */ }) {
                    Icon(Icons.Default.Mic, contentDescription = "Voice", tint = PrimaryGreen)
                }
                OutlinedTextField(
                    value = messageText,
                    onValueChange = { messageText = it },
                    modifier = Modifier.weight(1f).padding(vertical = 4.dp),
                    placeholder = { Text("Ask about routes, safety...") },
                    shape = RoundedCornerShape(24.dp),
                    maxLines = 3
                )
                IconButton(onClick = {
                    if (messageText.isNotBlank()) {
                        messages.add(AiMessage(messageText, true))
                        // Mock AI response
                        messages.add(AiMessage("Searching for the safest route to your destination...", false))
                        messageText = ""
                    }
                }) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send", tint = PrimaryGreen)
                }
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            // Suggested Prompts
            LazyColumn(
                modifier = Modifier.weight(1f).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(messages) { msg ->
                    AiChatBubble(msg)
                }
            }
            
            if (messages.size == 1) {
                Text(
                    "Try asking:",
                    modifier = Modifier.padding(horizontal = 16.dp),
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.Gray
                )
                Row(
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SuggestionChip(onClick = { messageText = "Find safest route" }, label = { Text("Safest route") })
                    SuggestionChip(onClick = { messageText = "Avoid traffic" }, label = { Text("Avoid traffic") })
                }
            }
        }
    }
}

data class AiMessage(val text: String, val isFromUser: Boolean)

@Composable
fun AiChatBubble(message: AiMessage) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = if (message.isFromUser) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Surface(
            color = if (message.isFromUser) PrimaryGreen else MaterialTheme.colorScheme.secondaryContainer,
            contentColor = if (message.isFromUser) Color.White else MaterialTheme.colorScheme.onSecondaryContainer,
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (message.isFromUser) 16.dp else 0.dp,
                bottomEnd = if (message.isFromUser) 0.dp else 16.dp
            )
        ) {
            Text(
                text = message.text,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                fontSize = 15.sp
            )
        }
    }
}
