package my.edu.umt.campusconnect.partA

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import my.edu.umt.campusconnect.databinding.ActivityBroadcastBinding

class BroadcastActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBroadcastBinding

    companion object {
        const val ACTION_CUSTOM_PING =
            "my.edu.umt.campusconnect.ACTION_CUSTOM_PING"
    }

    private var pingCount = 0
    private var receiversRegistered = false

    // Receiver 1: Airplane Mode
    private val airplaneReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            val isOn = intent?.getBooleanExtra("state", false) ?: false

            val message = if (isOn) {
                "Airplane Mode: ON"
            } else {
                "Airplane Mode: OFF"
            }

            binding.tvAirplane.text = message
            Toast.makeText(this@BroadcastActivity, message, Toast.LENGTH_SHORT).show()
        }
    }

    // Receiver 2: Custom Broadcast A
    private val receiverA = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            val number = intent?.getIntExtra("ping_number", 0) ?: 0
            Log.d("LAB", "Receiver A received ping $number")
        }
    }

    // Receiver 3: Custom Broadcast B
    private val receiverB = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            val number = intent?.getIntExtra("ping_number", 0) ?: 0
            Log.d("LAB", "Receiver B received ping $number")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityBroadcastBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnPing.setOnClickListener {
            pingCount++

            val intent = Intent(ACTION_CUSTOM_PING).apply {
                setPackage(packageName)
                putExtra("ping_number", pingCount)
            }

            sendBroadcast(intent)

            binding.tvPing.text =
                "Custom Broadcast sent: Ping $pingCount"
        }
    }

    override fun onStart() {
        super.onStart()

        if (!receiversRegistered) {
            ContextCompat.registerReceiver(
                this,
                airplaneReceiver,
                IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED),
                ContextCompat.RECEIVER_EXPORTED
            )

            ContextCompat.registerReceiver(
                this,
                receiverA,
                IntentFilter(ACTION_CUSTOM_PING),
                ContextCompat.RECEIVER_NOT_EXPORTED
            )

            ContextCompat.registerReceiver(
                this,
                receiverB,
                IntentFilter(ACTION_CUSTOM_PING),
                ContextCompat.RECEIVER_NOT_EXPORTED
            )

            receiversRegistered = true
        }
    }

    override fun onStop() {
        super.onStop()

        if (receiversRegistered) {
            unregisterReceiver(airplaneReceiver)
            unregisterReceiver(receiverA)
            unregisterReceiver(receiverB)

            receiversRegistered = false
        }
    }
}