
package my.edu.umt.campusconnect.partA

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityExplicitReceiverBinding

class ExplicitReceiverActivity : AppCompatActivity() {

    private lateinit var binding: ActivityExplicitReceiverBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityExplicitReceiverBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra(
            ExplicitSenderActivity.EXTRA_NAME
        ) ?: "(no name)"

        binding.tvGreeting.text = "Hello, $name!"

        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}
