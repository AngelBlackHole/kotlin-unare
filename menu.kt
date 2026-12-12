// Esta función solo se encarga de mostrar las opciones en pantalla[cite: 25, 29].
fun mostrarMenu() {
    println("1. Consultar pedido")
    println("2. Consultar envío")
    println("0. Salir")
}

// Esta función lee una opción y devuelve un 'Int' (': Int' indica el tipo de dato que regresa)[cite: 16, 25].
fun leerOpcion(): Int {
    var opcion: Int // Declaramos 'opcion' como entero; se le asignará valor dentro del ciclo[cite: 15, 26].

    // 'do while' ejecuta el bloque AL MENOS UNA VEZ antes de comprobar la condición al final[cite: 15, 25].
    do {
        print("Elige una opción: ")
        // Lee texto, intenta pasar a Int; si falla (es null), usa '?: -1' para darle -1 como valor inválido[cite: 15, 26].
        opcion = readln().toIntOrNull() ?: -1

        // '!in 0..2' significa: "no está dentro del rango del 0 al 2"[cite: 11, 12, 25].
        if (opcion !in 0..2) {
            println("Opción no válida")
        }
    } while (opcion !in 0..2) // Repite mientras la opción no sea 0, 1 o 2[cite: 25, 26].

    // Devuelve la opción válida a quien haya llamado a 'leerOpcion()'[cite: 16, 26].
    return opcion
}

fun main() {
    // Bandera booleana para controlar si el menú sigue abierto[cite: 25, 26].
    var continuar = true

    // 'while' revisa la condición ANTES de cada vuelta; mientras 'continuar' sea true, repite[cite: 15, 25].
    while (continuar) {
        mostrarMenu() // Llama a la función que imprime las opciones[cite: 25, 26].

        // Llama a 'leerOpcion()' y evalúa su resultado con 'when'[cite: 25, 26].
        when (leerOpcion()) {
            1 -> println("Estado: En preparación")
            2 -> println("Estado: Enviado")
            0 -> continuar = false // Cambia 'continuar' a false para salir del 'while' en la siguiente vuelta[cite: 25, 29].
        }
    }
}