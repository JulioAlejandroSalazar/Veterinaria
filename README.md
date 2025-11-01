# 🐾 Sistema de Gestión Veterinaria

## 📋 Descripción
Este proyecto implementa un **sistema de gestión veterinaria** en **Kotlin**, con ejecución desde la consola.  
Permite registrar dueños y mascotas, agendar consultas veterinarias, generar informes y validar correctamente la fecha y hora de atención.  
El sistema busca digitalizar la administración básica de una clínica veterinaria, manteniendo una estructura clara y validaciones esenciales.

---

## ⚙️ Funcionalidades principales

### 1. Registrar dueño y mascota
- Solicita información del dueño: **nombre**, **teléfono** y **correo electrónico**.
- Valida el correo mediante la función `validarCorreo()`.
- Registra la mascota asociada, incluyendo **nombre**, **especie**, **edad** y **fecha de última vacunación**.
- Muestra la información registrada y sugiere el tipo de vacuna recomendado:
    - Perro → vacuna anual
    - Gato → vacuna semestral
    - Otras especies → sin requerimiento especial

---

### 2. Registrar consulta
- Permite seleccionar una **mascota existente** y un **veterinario disponible**.
- Solicita **motivo**, **costo base**, **fecha** y **hora** de la consulta.
- Valida:
    - Fecha en formato `dd/MM/yyyy` (no puede ser anterior a la actual).
    - Hora en formato `HH:mm`, solo dentro del rango **08:00 a 16:00**.
- Registra la consulta y muestra un **resumen detallado** con los datos ingresados.

---

### 3. Ver informe de consultas
- Muestra todas las consultas registradas, incluyendo:
    - Información del dueño (nombre, teléfono y correo).
    - Datos de la mascota y motivo de atención.
    - Estado actual y costo final calculado.

---

### 4. Salir
- Finaliza el programa de forma segura mostrando el mensaje **“Hasta luego”**.

---

## 🧠 Principales validaciones

| Validación | Descripción |
|-------------|--------------|
| **Correo electrónico** | Comprueba que tenga un formato válido; si no, asigna `correo@invalido.com`. |
| **Fecha de vacunación / consulta** | Se ingresa en formato `dd/MM/yyyy` y se controla que no sea anterior a la fecha actual. |
| **Hora de consulta** | Se valida que esté entre **08:00 y 16:00** mediante `leerHora()`. |
| **Costo base** | Si la entrada no es numérica, se asigna un valor por defecto de **10.000**. |

