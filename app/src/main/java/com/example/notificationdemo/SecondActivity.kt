package com.example.notificationdemo
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.core.app.NotificationCompat
import androidx.core.app.RemoteInput

class SecondActivity : ComponentActivity() {
    private val KEY_REPLY = "key_reply"
    private val channelId = "com.example.notificationdemo.channel1"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.second_activity)
        receiveInput()
    }

    private fun receiveInput() {
        val intent: Intent = this.intent
        val remoteInput = RemoteInput.getResultsFromIntent(intent)
        if (remoteInput != null) {
            val inputString = remoteInput.getCharSequence(KEY_REPLY).toString()
            val result_text = findViewById<TextView>(R.id.result_text)
            result_text.text = inputString
            val replyNotification = NotificationCompat.Builder(this, channelId)
                .setSmallIcon(R.drawable.ic_notification_small)
                .setContentText("Your Reply Received")
                .build()
            val notificationManager: NotificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.notify(45, replyNotification)
        }
    }
}