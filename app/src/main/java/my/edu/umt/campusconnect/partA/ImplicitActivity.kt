
package my.edu.umt.campusconnect.partA

import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityImplicitBinding

class ImplicitActivity : AppCompatActivity() {

    private lateinit var binding: ActivityImplicitBinding

    private val umtSite = Uri.parse("https://www.umt.edu.my")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityImplicitBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Open website
        binding.btnWeb.setOnClickListener {
            launchSafely(Intent(Intent.ACTION_VIEW, umtSite))
        }

        // Open UMT location in map
        binding.btnMap.setOnClickListener {
            val geo = Uri.parse(
                "geo:0,0?q=" + Uri.encode("Universiti Malaysia Terengganu")
            )

            launchSafely(Intent(Intent.ACTION_VIEW, geo))
        }

        // Share text using Android chooser
        binding.btnShare.setOnClickListener {
            val send = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(
                    Intent.EXTRA_TEXT,
                    "Join the CampusConnect lab today!"
                )
            }

            startActivity(Intent.createChooser(send, "Share via"))
        }

        // Open email application
        binding.btnEmail.setOnClickListener {
            val mail = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(
                    Intent.EXTRA_EMAIL,
                    arrayOf("lecturer@example.com")
                )
                putExtra(Intent.EXTRA_SUBJECT, "Lab A2")
            }

            launchSafely(mail)
        }

        // Check whether a browser is visible
        binding.btnCheck.setOnClickListener {
            val browserIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.google.com")
            ).apply {
                addCategory(Intent.CATEGORY_BROWSABLE)
            }

            val browser = packageManager.resolveActivity(
                browserIntent,
                PackageManager.MATCH_DEFAULT_ONLY
            )

            binding.tvResult.text =
                if (browser != null) {
                    "A browser is visible"
                } else {
                    "No visible app"
                }
        }
    }

    // Handle situations where no app can perform the action
    private fun launchSafely(intent: Intent) {
        try {
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            binding.tvResult.text =
                "No app can handle: ${intent.action}"
        }
    }
}
