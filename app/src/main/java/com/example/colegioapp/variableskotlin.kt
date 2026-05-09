fun main() {

    val nombreColegio = "Gimnasio Pedagógico Paulo Freire"
    val nombreEstudiante = "Juan Pérez"
    val grado = "10A"
    val promedio = 4.5
    val estudianteActivo = true

    println("Colegio: $nombreColegio")
    println("Estudiante: $nombreEstudiante")
    println("Grado: $grado")
    println("Promedio: $promedio")
    println("¿Estudiante activo?: $estudianteActivo")

    // Lista de materias
    val materias = listOf(
        "Matemáticas",
        "Inglés",
        "Programación",
        "Ciencias"
    )

    println(materias)

    // Información tipo mapa
    val estudiante = mapOf(
        "nombre" to "Juan Pérez",
        "grado" to "10A",
        "promedio" to 4.5
    )

    println(estudiante)

    // Nullabilidad
    val correoInstitucional : String? = null

    println(correoInstitucional)
}