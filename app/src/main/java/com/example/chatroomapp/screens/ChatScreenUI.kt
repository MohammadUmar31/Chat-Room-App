package com.example.chatroomapp.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.chatroomapp.repository.MessageViewModel
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect

import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.lazy.rememberLazyListState

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ChatScreenUI(
    roomId : String,
    messageViewModel : MessageViewModel= viewModel()
){
    val messages by messageViewModel.messages.observeAsState(emptyList())
    val text = remember{ mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(roomId) {
        messageViewModel.setRoomId(roomId)
    }

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .systemBarsPadding()
            .imePadding()
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            state = listState
        ) {
            items(messages){message->
                ChatMessageItem(
                    message = message,
                    isSentByCurrentUser = message.senderId == messageViewModel.currentUser.value?.email
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = text.value,
                onValueChange = {text.value=it},
                textStyle = TextStyle.Default.copy(fontSize = 16.sp),
                modifier = Modifier.padding(8.dp).weight(1f).height(60.dp),
                shape = RoundedCornerShape(16.dp),
                label = {Text("Type your message")}
            )
            IconButton(
                onClick = {
                    if(text.value.isNotBlank()){
                        messageViewModel.sendMessage(text.value.trim())
                        text.value = ""
                    }
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = "Send Icon"
                )
            }
        }
    }
}