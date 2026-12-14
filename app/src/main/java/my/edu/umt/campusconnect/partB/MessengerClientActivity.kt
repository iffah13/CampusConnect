package my.edu.umt.campusconnect.partB

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import android.os.Process
import android.os.RemoteException
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityMessengerClientBinding

class MessengerClientActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMessengerClientBinding

    private var serviceMessenger: Messenger? = null
    private var bound = false

    private var benchmarkRunning = false
    private var benchmarkCompleted = 0
    private var benchmarkStartTime = 0L

    companion object {
        private const val TOTAL_REQUESTS = 1000
    }

    // Receive replies from MessengerService
    private val replyHandler = Handler(Looper.getMainLooper()) { message ->

        if (message.what == MessengerService.MSG_REPLY) {

            val replyText = message.data.getString(
                MessengerService.KEY_TEXT
            ) ?: "No reply"

            val servicePid = message.data.getInt(
                MessengerService.KEY_PID
            )

            if (benchmarkRunning) {
                benchmarkCompleted++

                if (benchmarkCompleted < TOTAL_REQUESTS) {
                    sendBenchmarkRequest()
                } else {
                    benchmarkRunning = false

                    val elapsedMs =
                        (System.nanoTime() - benchmarkStartTime) / 1_000_000.0

                    binding.tvReply.text =
                        "1000 Messenger round trips completed\n" +
                                "Time: %.3f milliseconds".format(elapsedMs)

                    Log.d(
                        "LAB",
                        "1000 Messenger round trips: $elapsedMs milliseconds"
                    )
                }

            } else {
                binding.tvReply.text =
                    "$replyText\nService PID: $servicePid\nMy PID: ${Process.myPid()}"

                Log.d("LAB", "Reply received from service PID: $servicePid")
            }
        }

        true
    }

    private val clientMessenger = Messenger(replyHandler)

    // Connect to MessengerService
    private val connection = object : ServiceConnection {

        override fun onServiceConnected(
            name: ComponentName?,
            binder: IBinder?
        ) {
            serviceMessenger = Messenger(binder)
            bound = true

            val intent = Intent(
                this@MessengerClientActivity,
                MessengerService::class.java
            )

            binding.tvStatus.text =
                "Connected to remote service.\nMy PID: ${Process.myPid()}"

            Log.d("LAB", "Messenger connected")
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            serviceMessenger = null
            bound = false
            benchmarkRunning = false

            binding.tvStatus.text = "Service Disconnected"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMessengerClientBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Send normal message
        binding.btnSend.setOnClickListener {

            val text = binding.etText.text.toString().trim()

            if (text.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please enter a message",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                sendMessage(text)
            }
        }

        // Benchmark 1000 round trips
        binding.btnBench.setOnClickListener {

            if (!bound || serviceMessenger == null) {
                Toast.makeText(
                    this,
                    "Service not connected yet",
                    Toast.LENGTH_SHORT
                ).show()
            } else if (!benchmarkRunning) {

                benchmarkRunning = true
                benchmarkCompleted = 0
                benchmarkStartTime = System.nanoTime()

                binding.tvReply.text = "Running 1000 round trips..."

                sendBenchmarkRequest()
            }
        }
    }

    private fun sendMessage(text: String) {

        val messenger = serviceMessenger

        if (!bound || messenger == null) {
            Toast.makeText(
                this,
                "Service not connected yet",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val message = Message.obtain(
            null,
            MessengerService.MSG_SEND
        ).apply {
            data = Bundle().apply {
                putString(MessengerService.KEY_TEXT, text.take(200))
            }

            replyTo = clientMessenger
        }

        try {
            messenger.send(message)
        } catch (e: RemoteException) {
            Log.e("LAB", "Unable to send message", e)
        }
    }

    private fun sendBenchmarkRequest() {

        val messenger = serviceMessenger ?: return

        val message = Message.obtain(
            null,
            MessengerService.MSG_SEND
        ).apply {
            data = Bundle().apply {
                putString(
                    MessengerService.KEY_TEXT,
                    "Benchmark request ${benchmarkCompleted + 1}"
                )
            }

            replyTo = clientMessenger
        }

        try {
            messenger.send(message)
        } catch (e: RemoteException) {
            benchmarkRunning = false
            Log.e("LAB", "Benchmark failed", e)
        }
    }

    override fun onStart() {
        super.onStart()

        val intent = Intent(this, MessengerService::class.java)

        bindService(
            intent,
            connection,
            Context.BIND_AUTO_CREATE
        )
    }

    override fun onStop() {
        super.onStop()

        benchmarkRunning = false

        if (bound) {
            unbindService(connection)
            bound = false
            serviceMessenger = null
        }
    }
}
