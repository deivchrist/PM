package Acuario

fun crearPeces() {
    val tiburon = Tiburon()
    val pezPayaso = PezPayaso()

    println("Tiburón color: ${tiburon.color}")
    tiburon.comer()

    println("Pez Payaso color: ${pezPayaso.color}")
    pezPayaso.comer()
}

fun main() {
    println("=== Creación de Peces ===")
    crearPeces()
}
