
package my.edu.umt.campusconnect.partB

import android.app.Service
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import android.os.Process
import android.os.RemoteException
import android.util.Log

class MessengerService : Service() {

    companion object {
        const val MSG_SEND = 1
        const val MSG_REPLY = 2

        const val KEY_TEXT = "text"
        const val KEY_PID = "pid"
    }

    private class IncomingHandler : Handler(Looper.getMainLooper()) {

        override fun handleMessage(msg: Message) {

            when (msg.what) {

                MSG_SEND -> {
                    val receivedText = msg.data
                        .getString(KEY_TEXT)
                        .orEmpty()
                        .take(200)

                    Log.d("LAB", "Service received: $receivedText")

                    val reply = Message.obtain(null, MSG_REPLY).apply {
                        data = Bundle().apply {
                            putString(
                                KEY_TEXT,
                                "Service received: $receivedText"
                            )
                            putInt(KEY_PID, Process.myPid())
                        }
                    }

                    try {
                        msg.replyTo?.send(reply)
                    } catch (e: RemoteException) {
                        Log.w("LAB", "Client is gone")
                    }
                }

                else -> super.handleMessage(msg)
            }
        }
    }

    private lateinit var messenger: Messenger

    override fun onCreate() {
        super.onCreate()
        messenger = Messenger(IncomingHandler())
        Log.d("LAB", "MessengerService created. PID: ${Process.myPid()}")
    }

    override fun onBind(intent: Intent): IBinder {
        Log.d("LAB", "MessengerService onBind")
        return messenger.binder
    }
}
