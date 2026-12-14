package my.edu.umt.campusconnect.partA

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import my.edu.umt.campusconnect.R

class DisplayFragment : Fragment() {

    private val viewModel: SharedCounterViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_display, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val tvNote =
            view.findViewById<android.widget.TextView>(R.id.tvNote)

        val tvCount =
            view.findViewById<android.widget.TextView>(R.id.tvCount)

        parentFragmentManager.setFragmentResultListener(
            "note_request",
            viewLifecycleOwner
        ) { _, bundle ->
            val note = bundle.getString("note")
            tvNote.text = "Note: ${note ?: ""}"
        }

        viewModel.count.observe(viewLifecycleOwner) { count ->
            tvCount.text = "Count: $count"
        }
    }
}
