package my.edu.umt.campusconnect.partA

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ChoiceActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_CHOICE = "extra_choice"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = android.widget.LinearLayout(this).apply {
            orientation = android.widget.LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }

        val title = android.widget.TextView(this).apply {
            text = "Choose an Option"
            textSize = 22f
            setPadding(0, 20, 0, 30)
        }

        val buttonA = Button(this).apply {
            text = "Option A"
            setOnClickListener {
                returnChoice("Option A")
            }
        }

        val buttonB = Button(this).apply {
            text = "Option B"
            setOnClickListener {
                returnChoice("Option B")
            }
        }

        layout.addView(title)
        layout.addView(buttonA)
        layout.addView(buttonB)

        setContentView(layout)
    }

    private fun returnChoice(choice: String) {
        val result = intent
        result.putExtra(EXTRA_CHOICE, choice)
        setResult(Activity.RESULT_OK, result)
        finish()
    }
}
