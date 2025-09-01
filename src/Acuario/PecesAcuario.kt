package Acuario

interface AccionPez {
    fun comer()
}

open class Pez(val color: String)

class Tiburon : Pez("Gris"), AccionPez {
    override fun comer() {
        println("cazar y comer peces")
    }
}

class PezPayaso : Pez("Naranja"), AccionPez {
    override fun comer() {
        println("comer algas")
    }
}
