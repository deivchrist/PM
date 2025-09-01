package Acuario

class Acuario(
    var largo: Int = 100,
    var ancho: Int = 20,
    var alto: Int = 40
) {
    var volumen: Int
        get() = largo * ancho * alto / 1000
        set(value) {
            alto = (value * 1000) / (largo * ancho)
        }

    constructor(numeroDePeces: Int) : this() {
        val agua = numeroDePeces * 2000
        val factor = 0.8
        alto = ((agua / factor) / (largo * ancho)).toInt()
    }

    fun imprimirTamano() {
        println("Largo: $largo cm Ancho: $ancho cm Alto: $alto cm")
        println("Volumen: $volumen litros")
    }
}
