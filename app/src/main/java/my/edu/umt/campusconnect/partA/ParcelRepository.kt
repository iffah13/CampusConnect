
package my.edu.umt.campusconnect.partA

object ParcelRepository {

    private val students = listOf(
        Student(1, "Nurul Afiqah", "iffah@gmail.com"),
        Student(2, "Ali Ahmad", "ali@gmail.com"),
        Student(3, "Siti Aminah", "siti@gmail.com")
    )

    fun getStudent(id: Int): Student? {
        return students.find { it.id == id }
    }
}
