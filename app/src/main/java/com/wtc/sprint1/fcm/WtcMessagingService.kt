package com.wtc.sprint1.fcm

import android.util.Log
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.wtc.sprint1.data.model.Message
import com.wtc.sprint1.data.repository.MessageRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class WtcMessagingService : FirebaseMessagingService() {

    @Inject
    lateinit var repository: MessageRepository

    private val job = SupervisorJob()
    private val scope = CoroutineScope(Dispatchers.IO + job)

    override fun onNewToken(token: String) {
        Log.d("WTC", "FCM token (onNewToken): $token")
    }

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        Log.d("WTC", "FCM msg data: ${remoteMessage.data}")

        val conversaId = remoteMessage.data["conversaId"]
        val template = remoteMessage.data["template"]

        if (conversaId != null && template != null) {
            val message = Message(
                conversaId = conversaId,
                template = template,
                sentBy = "operator"
            )
            scope.launch {
                repository.insertMessage(message)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        job.cancel()
    }
}
