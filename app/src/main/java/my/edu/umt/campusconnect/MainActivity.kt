
package my.edu.umt.campusconnect

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityMainBinding
import my.edu.umt.campusconnect.partA.ExplicitSenderActivity
import my.edu.umt.campusconnect.partA.ImplicitActivity
import my.edu.umt.campusconnect.partA.ParcelSenderActivity
import my.edu.umt.campusconnect.partA.ResultApiActivity
import my.edu.umt.campusconnect.partA.FragmentLabActivity
import my.edu.umt.campusconnect.partA.BroadcastActivity
import my.edu.umt.campusconnect.partB.BoundServiceActivity
import my.edu.umt.campusconnect.partB.MessengerClientActivity

data class Lab(
    val code: String,
    val title: String,
    val slide: String,
    val activity: Class<*>
)

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val labs = listOf(
        Lab("A1", "Explicit Intent", "5.2", ExplicitSenderActivity::class.java),
        Lab("A2", "Implicit Intent", "5.2", ImplicitActivity::class.java),
        Lab("A3", "Parcelable and Bundle", "5.3", ParcelSenderActivity::class.java),
        Lab("A4", "Activity Result API", "5.4", ResultApiActivity::class.java),
        Lab("A5", "Fragments and Shared ViewModel", "5.5", FragmentLabActivity::class.java),
        Lab("A6", "Broadcast", "5.6", BroadcastActivity::class.java),
        Lab("B1", "Bound Service", "5.7–5.8", BoundServiceActivity::class.java),
        Lab("B2", "Messenger IPC", "5.7–5.9", MessengerClientActivity::class.java),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        labs.forEach { lab ->
            val button = Button(this).apply {
                text = "${lab.code} - ${lab.title}\nSlide ${lab.slide}"
                textSize = 15f

                setOnClickListener {
                    startActivity(
                        Intent(this@MainActivity, lab.activity)
                    )
                }
            }

            binding.labContainer.addView(button)
        }
    }
}
