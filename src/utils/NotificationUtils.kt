package utils

import model.Consulta
import java.time.LocalDate

fun enviarRecordatorios(consultas: List<Consulta>) {
    val hoy = LocalDate.now()
    val pendientes = consultas.filter { it.estado == "Pendiente" && it.fecha.isBefore(hoy.plusDays(7)) }

    if (pendientes.isEmpty()) {
        println("No hay recordatorios pendientes.")
    } else {
        println("\n=== Recordatorios ===")
        pendientes.forEach {
            val correo = it.mascota.dueño.correo
            correo.let { email ->
                println("Recordatorio enviado a $email por consulta de ${it.mascota.nombre} (${it.motivo})")
            }
        }
    }
}
