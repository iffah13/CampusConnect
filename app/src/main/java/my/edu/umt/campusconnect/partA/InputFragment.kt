
package my.edu.umt.campusconnect.partA

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import my.edu.umt.campusconnect.R

class InputFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_input, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val etNote = view.findViewById<android.widget.EditText>(R.id.etNote)
        val btnSend = view.findViewById<android.widget.Button>(R.id.btnSendNote)

        btnSend.setOnClickListener {
            val note = etNote.text.toString()

            parentFragmentManager.setFragmentResult(
                "note_request",
                Bundle().apply {
                    putString("note", note)
                }
            )
        }
    }
}
