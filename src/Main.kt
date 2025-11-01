package veterinaria

import model.*
import utils.*
import java.time.LocalDate

fun main() {
    val mascotas = mutableListOf<Mascota>()
    val consultas = mutableListOf<Consulta>()
    val veterinarios = mutableListOf<Veterinario>()

    // veterinarios pre-registrados
    veterinarios.add(Veterinario("Dr. Pérez", "Caninos", true))
    veterinarios.add(Veterinario("Dra. López", "Felinos", false))
    veterinarios.add(Veterinario("Dr. Soto", "Exóticos", true))

    println("=== SISTEMA DE GESTIÓN VETERINARIA ===")

    while (true) {
        println(
            """
            |1. Registrar dueño y mascota
            |2. Registrar consulta
            |3. Ver informe de consultas
            |4. Salir
            |Seleccione una opción:
            """.trimMargin()
        )

        when (leerEntero("")) {
            1 -> registrarMascota(mascotas)
            2 -> registrarConsulta(mascotas, consultas, veterinarios)
            3 -> generarInforme(consultas)
            4 -> {
                println("Hasta luego")
                return
            }
            else -> println("Opción inválida.")
        }
    }
}

// ----- funciones principales -----

fun registrarMascota(mascotas: MutableList<Mascota>) {
    val nombreDueño = leerTexto("Nombre del dueño:")
    val telefono = leerTexto("Teléfono:")
    var correo = leerTexto("Correo electrónico:")
    if (!validarCorreo(correo)) {
        println("Correo inválido. Se usará valor por defecto.")
        correo = "correo@invalido.com"
    }
    val dueño = Dueño(nombreDueño, telefono, correo)

    val nombreMascota = leerTexto("Nombre de la mascota:")
    val especie = leerTexto("Especie:")
    val edad = leerEntero("Edad:")
    val fechaUltimaVacuna = leerFecha("Última fecha de vacunación (dd/MM/yyyy):")

    val mascota = Mascota(nombreMascota, especie, edad, dueño, fechaUltimaVacuna)
    mascotas.add(mascota)

    println("\n${mascota.mostrarInformacion()}")

    // flujo de control para tipo de vacuna
    val tipoVacuna = when {
        especie.equals("perro", true) && edad >= 1 -> "Vacuna anual"
        especie.equals("gato", true) && edad < 1 -> "Vacuna semestral"
        else -> "No requiere vacuna"
    }
    println("Recomendación: $tipoVacuna")
}

fun registrarConsulta(
    mascotas: List<Mascota>,
    consultas: MutableList<Consulta>,
    veterinarios: List<Veterinario>
) {
    if (mascotas.isEmpty()) {
        println("No hay mascotas registradas.")
        return
    }

    val nombreMascota = leerTexto("Ingrese el nombre de la mascota:")
    val mascota = mascotas.find { it.nombre.equals(nombreMascota, true) }

    if (mascota == null) {
        println("Mascota no encontrada.")
        return
    }

    println("Veterinarios disponibles:")
    veterinarios.filter { it.disponible }.forEach { println("- ${it.nombre} (${it.especialidad})") }

    val nombreVet = leerTexto("Seleccione veterinario:")
    val veterinario = veterinarios.find { it.nombre.equals(nombreVet, true) }

    if (veterinario == null || !veterinario.disponible) {
        println("Veterinario no disponible.")
        return
    }

    val motivo = leerTexto("Motivo de la consulta:")
    val costo = try {
        leerDouble("Costo base de la consulta:")
    } catch (e: NumberFormatException) {
        println("Entrada inválida. Se asignará costo base $10,000.")
        10000.0
    }

    val fechaConsulta = leerFecha("Ingrese la fecha de la consulta (dd/MM/yyyy):")
    val horaConsulta = leerHora("Ingrese la hora de la consulta (HH:mm):")

    if (fechaConsulta.isBefore(LocalDate.now())) {
        println("La fecha no puede ser anterior a hoy.")
        return
    }

    val consulta = Consulta(mascota, veterinario, fechaConsulta, horaConsulta, motivo, costo)
    consultas.add(consulta)

    println("\nConsulta registrada para las $horaConsulta del $fechaConsulta")
    println(consulta.generarResumen())

}

fun generarInforme(consultas: List<Consulta>) {
    if (consultas.isEmpty()) {
        println("No hay consultas registradas.")
        return
    }

    println("\n=== INFORME DE CONSULTAS ===")
    for (consulta in consultas) {
        val dueño = consulta.mascota.dueño
        println(
            """
            Dueño: ${dueño.nombre} | Tel: ${dueño.telefono} | Correo: ${dueño.correo}
            Mascota: ${consulta.mascota.nombre} (${consulta.mascota.especie})
            Motivo: ${consulta.motivo}
            Estado: ${consulta.estado}
            Costo final: ${consulta.calcularCostoFinal()}
            ---------------------------
            """.trimIndent()
        )
    }
}
