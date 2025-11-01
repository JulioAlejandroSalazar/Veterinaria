package utils

fun validarCorreo(correo: String?): Boolean {
    return correo?.contains("@") == true && correo.contains(".")
}
