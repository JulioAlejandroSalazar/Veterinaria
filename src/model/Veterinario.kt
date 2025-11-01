package model

class Veterinario(
    nombre: String,
    val especialidad: String,
    var disponible: Boolean
) : Usuario(nombre, "N/A", "N/A")
