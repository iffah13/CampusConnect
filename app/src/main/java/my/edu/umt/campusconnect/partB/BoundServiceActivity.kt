package my.edu.umt.campusconnect.partB

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.os.Process
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityBoundServiceBinding

class BoundServiceActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBoundServiceBinding

    private var service: CounterService? = null
    private var bound = false
    private var loopRunning = false

    // Connect Activity to CounterService
    private val connection = object : ServiceConnection {

        override fun onServiceConnected(
            name: ComponentName?,
            binder: IBinder?
        ) {
            val localBinder = binder as CounterService.LocalBinder

            service = localBinder.getService()
            bound = true

            Log.d("LAB", "Binder class = ${binder.javaClass.name}")

            binding.tvStatus.text =
                "Bound. Service PID: ${service?.pid()}\nMy PID: ${Process.myPid()}"
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            service = null
            bound = false

            binding.tvStatus.text = "Disconnected"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityBoundServiceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Next Number
        binding.btnNext.setOnClickListener {
            val currentService = service

            if (currentService != null) {
                binding.tvNumber.text =
                    "Number: ${currentService.nextNumber()}"
            } else {
                Toast.makeText(
                    this,
                    "Not bound yet",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // Start Service
        binding.btnStart.setOnClickListener {
            val intent = Intent(this, CounterService::class.java)
            startService(intent)

            Toast.makeText(
                this,
                "Service Started",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Stop Service
        binding.btnStop.setOnClickListener {
            val intent = Intent(this, CounterService::class.java)
            stopService(intent)

            Toast.makeText(
                this,
                "Service Stopped",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Call 1000 Times
        binding.btnLoop.setOnClickListener {
            val currentService = service

            if (currentService != null) {
                val startTime = System.nanoTime()

                repeat(1000) {
                    currentService.nextNumber()
                }

                val elapsedTime =
                    (System.nanoTime() - startTime) / 1000

                binding.tvNumber.text =
                    "1000 calls completed\nTime: $elapsedTime microseconds\nNumber: ${currentService.nextNumber()}"

                Log.d("LAB", "1000 local calls: $elapsedTime microseconds")

            } else {
                Toast.makeText(
                    this,
                    "Not bound yet",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun onStart() {
        super.onStart()

        val intent = Intent(this, CounterService::class.java)

        bindService(
            intent,
            connection,
            Context.BIND_AUTO_CREATE
        )
    }

    override fun onStop() {
        super.onStop()

        if (bound) {
            unbindService(connection)
            bound = false
            service = null
        }
    }
}
