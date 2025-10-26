package com.wtc.sprint1.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.wtc.sprint1.data.model.Message
import kotlinx.coroutines.flow.Flow

@Dao
interface MessageDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: Message)

    @Query("SELECT * FROM messages WHERE conversaId = :conversaId ORDER BY timestamp ASC")
    fun getMessagesForConversation(conversaId: String): Flow<List<Message>>

}
