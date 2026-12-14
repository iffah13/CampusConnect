
package my.edu.umt.campusconnect.partA

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityParcelReceiverBinding

class ParcelReceiverActivity : AppCompatActivity() {

    private lateinit var binding: ActivityParcelReceiverBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityParcelReceiverBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val receivedStudent: Student? =
            if (Build.VERSION.SDK_INT >= 33) {
                intent.getParcelableExtra(
                    "student",
                    Student::class.java
                )
            } else {
                @Suppress("DEPRECATION")
                intent.getParcelableExtra<Student>("student")
            }

        val studentId = intent.getIntExtra("student_id", -1)

        val student = receivedStudent
            ?: ParcelRepository.getStudent(studentId)

        binding.tvStudentDetails.text =
            if (student != null) {
                """
                Student Details

                ID: ${student.id}
                Name: ${student.name}
                Email: ${student.email}

                Data received successfully!
                """.trimIndent()
            } else {
                "Student not found."
            }

        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}
