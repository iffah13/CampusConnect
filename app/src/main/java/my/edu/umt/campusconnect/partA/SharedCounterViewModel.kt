
package my.edu.umt.campusconnect.partA

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedCounterViewModel : ViewModel() {

    private val _count = MutableLiveData(0)

    val count: LiveData<Int> = _count

    fun increaseCount() {
        _count.value = (_count.value ?: 0) + 1
    }
}
