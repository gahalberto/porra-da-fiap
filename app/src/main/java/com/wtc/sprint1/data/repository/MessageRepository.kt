package com.wtc.sprint1.data.repository

import com.wtc.sprint1.data.local.MessageDao
import com.wtc.sprint1.data.model.Message
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MessageRepository @Inject constructor(private val messageDao: MessageDao) {

    suspend fun insertMessage(message: Message) {
        messageDao.insertMessage(message)
    }

    fun getMessagesForConversation(conversaId: String): Flow<List<Message>> {
        return messageDao.getMessagesForConversation(conversaId)
    }
}
