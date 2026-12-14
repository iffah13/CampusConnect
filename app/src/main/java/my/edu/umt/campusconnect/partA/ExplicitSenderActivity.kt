package my.edu.umt.campusconnect.partA

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityExplicitSenderBinding

class ExplicitSenderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityExplicitSenderBinding

    companion object {
        const val EXTRA_NAME = "extra_name"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityExplicitSenderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSend.setOnClickListener {

            val name = binding.etName.text.toString().trim()

            if (name.isEmpty()) {
                binding.etName.error = "Please enter your name"
                return@setOnClickListener
            }

            val intent = Intent(
                this,
                ExplicitReceiverActivity::class.java
            )

            intent.putExtra(EXTRA_NAME, name)

            startActivity(intent)
        }
    }
}
