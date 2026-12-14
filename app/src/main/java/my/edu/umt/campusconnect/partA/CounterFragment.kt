package my.edu.umt.campusconnect.partA

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import my.edu.umt.campusconnect.R

class CounterFragment : Fragment() {

    private val viewModel: SharedCounterViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_counter, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        view.findViewById<android.widget.Button>(R.id.btnPlus)
            .setOnClickListener {
                viewModel.increaseCount()
            }
    }
}
