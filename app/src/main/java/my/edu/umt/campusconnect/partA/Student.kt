
package my.edu.umt.campusconnect.partA

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.io.Serializable

@Parcelize
data class Student(
    val id: Int,
    val name: String,
    val email: String
) : Parcelable, Serializable
