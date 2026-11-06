data class Student(
    val id: Int,
    val name: String,
    val major: String,
    val email: String = "",
    val phone: String = "",
)
fun findStudentById(id: Int): Student? =
    sampleStudents.find { it.id == id }