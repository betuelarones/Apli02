package Juego

// Clase abstracta
abstract class Personaje {
    abstract val nombre: String
    abstract val tipo: String
}

// Interfaz
interface AccionPersonaje {
    fun atacar()
}

// Subclases que heredan de Personaje
class Guerrero : Personaje(), AccionPersonaje {
    override val nombre = "Thorin"
    override val tipo = "Guerrero"

    override fun atacar() {
        println("$nombre ataca con su espada  causando gran daño.")
    }
}

class Mago : Personaje(), AccionPersonaje {
    override val nombre = "Gandalf"
    override val tipo = "Mago"

    override fun atacar() {
        println("$nombre lanza un poderoso hechizo  causando daño mágico.")
    }
}
