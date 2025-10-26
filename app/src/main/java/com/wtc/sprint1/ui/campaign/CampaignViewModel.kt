package com.wtc.sprint1.ui.campaign

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wtc.sprint1.data.model.CampaignTemplate
import com.wtc.sprint1.data.repository.MessageRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.serialization.json.Json
import javax.inject.Inject

@HiltViewModel
class CampaignViewModel @Inject constructor(
    private val repository: MessageRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val messageId: Long = checkNotNull(savedStateHandle["messageId"])

    val campaign: StateFlow<CampaignTemplate?> = repository.getMessagesForConversation("conv1")
        .map { messages ->
            messages.find { it.id == messageId }?.let {
                Json.decodeFromString<CampaignTemplate>(it.template)
            }
        }
        .filterNotNull()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

}
