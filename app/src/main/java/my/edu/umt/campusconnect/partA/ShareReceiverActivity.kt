
package my.edu.umt.campusconnect.partA

import android.os.Bundle
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityShareReceiverBinding

class ShareReceiverActivity : AppCompatActivity() {

    private lateinit var binding: ActivityShareReceiverBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityShareReceiverBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Read shared text
        val sharedText = intent.getStringExtra(Intent.EXTRA_TEXT)

        // Validate incoming text
        val safeText = sharedText
            ?.takeIf { it.isNotBlank() }
            ?.take(500)

        binding.tvShared.text = safeText ?: "No valid text received"

        binding.btnDone.setOnClickListener {
            finish()
        }
    }
}
