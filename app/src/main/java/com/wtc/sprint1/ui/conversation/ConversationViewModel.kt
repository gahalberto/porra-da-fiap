package com.wtc.sprint1.ui.conversation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wtc.sprint1.data.model.CampaignTemplate
import com.wtc.sprint1.data.model.Message
import com.wtc.sprint1.data.repository.MessageRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.serialization.json.Json
import javax.inject.Inject

@HiltViewModel
class ConversationViewModel @Inject constructor(
    private val repository: MessageRepository
) : ViewModel() {

    // Assume um ID de conversa fixo para esta sprint
    private val conversaId = "conv1"

    val messages: StateFlow<List<MessageUi>> = repository.getMessagesForConversation(conversaId)
        .map { messages ->
            messages.map { message ->
                val template = Json.decodeFromString<CampaignTemplate>(message.template)
                MessageUi(message = message, campaignTemplate = template)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    data class MessageUi(
        val message: Message,
        val campaignTemplate: CampaignTemplate
    )
}
