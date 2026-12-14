
package my.edu.umt.campusconnect.partA

import android.content.Intent
import android.os.Bundle
import android.os.Parcel
import android.os.SystemClock
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityParcelSenderBinding
import java.io.ByteArrayOutputStream
import java.io.ObjectOutputStream

class ParcelSenderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityParcelSenderBinding

    private val student = Student(
        id = 1,
        name = "Nurul Afiqah",
        email = "iffah@gmail.com"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityParcelSenderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSendObject.setOnClickListener {
            val intent = Intent(this, ParcelReceiverActivity::class.java)
            intent.putExtra("student", student as android.os.Parcelable)
            startActivity(intent)
        }

        binding.btnSendId.setOnClickListener {
            val intent = Intent(this, ParcelReceiverActivity::class.java)
            intent.putExtra("student_id", student.id)
            startActivity(intent)
        }

        binding.btnBenchmark.setOnClickListener {
            comparePerformance()
        }

        binding.btnTooBig.setOnClickListener {
            binding.tvResult.text = """
                Large Data Test

                Sending too much data through an Intent
                can cause TransactionTooLargeException.

                Recommended solution:
                Send only the Student ID and retrieve
                the full Student object when needed.
            """.trimIndent()
        }
    }

    private fun comparePerformance() {

        val iterations = 10000

        val parcelStart = SystemClock.elapsedRealtime()

        repeat(iterations) {
            val parcel = Parcel.obtain()
            student.writeToParcel(parcel, 0)
            parcel.recycle()
        }

        val parcelTime =
            SystemClock.elapsedRealtime() - parcelStart

        val serialStart = SystemClock.elapsedRealtime()

        repeat(iterations) {
            val output = ByteArrayOutputStream()
            val objectOutput = ObjectOutputStream(output)

            objectOutput.writeObject(student)
            objectOutput.close()
        }

        val serialTime =
            SystemClock.elapsedRealtime() - serialStart

        binding.tvResult.text = """
            Performance Benchmark

            Number of iterations: $iterations

            Parcelable time: $parcelTime ms
            Serializable time: $serialTime ms

            Note: Results may vary depending
            on the device.
        """.trimIndent()
    }
}
