package Juego

fun crearPersonajes() {
    val g = Guerrero()
    println("${g.nombre} es un ${g.tipo}")
    g.atacar()

    val m = Mago()
    println("${m.nombre} es un ${m.tipo}")
    m.atacar()
}

fun main() {
    crearPersonajes()
}
