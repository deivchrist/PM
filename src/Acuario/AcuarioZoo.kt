package Acuario

open class Animal(val nombre: String) {
    open fun descripcion(): String = nombre
}

class Delfin(nombre: String) : Animal(nombre) {
    override fun descripcion(): String = "Delfín llamado $nombre"
}

class AcuarioZoo {
    private val animales = mutableListOf<Animal>()

    fun agregarAnimal(animal: Animal) {
        animales.add(animal)
    }

    fun mostrarHabitantes() {
        println("Habitantes del Acuario:")
        for (animal in animales) {
            println(animal.descripcion())
        }
    }
}
