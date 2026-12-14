package my.edu.umt.campusconnect.partA

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.R

class FragmentLabActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fragment_lab)

        if (savedInstanceState == null) {

            supportFragmentManager.beginTransaction()
                .replace(R.id.headerContainer, HeaderFragment.newInstance("CampusConnect A5"))
                .replace(R.id.inputContainer, InputFragment())
                .replace(R.id.counterContainer, CounterFragment())
                .replace(R.id.displayContainer, DisplayFragment())
                .commit()
        }
    }
}
