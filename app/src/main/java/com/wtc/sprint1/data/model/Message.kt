package com.wtc.sprint1.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "messages")
data class Message(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val conversaId: String,
    val template: String, // Armazenaremos o JSON do template aqui
    val timestamp: Long = System.currentTimeMillis(),
    val sentBy: String = "operator" // "operator" ou "user"
)
