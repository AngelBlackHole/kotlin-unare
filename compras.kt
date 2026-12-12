// 'fun main()' es la función principal: aquí SIEMPRE empieza a ejecutarse el programa[cite: 20, 37].
fun main() {
    // Imprime un texto en consola sin saltar de línea al final.
    print("Importe (pesos): ")

    // 'readln()' lee lo que el usuario escriba en consola como texto (String).
    // '.toDoubleOrNull()' intenta convertir ese texto a número decimal (Double).
    // Si el usuario escribe letras, deja vacío o algo inválido, devuelve 'null' en vez de tronar el programa[cite: 20].
    // 'val' significa que la variable NO se va a reasignar después[cite: 39].
    val importe = readln().toDoubleOrNull()

    // 'if' revisa si el importe es nulo ('null') O ('||') menor o igual a 0.0[cite: 20, 55].
    if (importe == null || importe <= 0.0) {
        println("Importe no válido")
        // 'return' corta la ejecución de 'main()' aquí mismo para no calcular nada con un dato malo[cite: 20].
        return
    }

    print("Método (1 tarjeta, 2 transferencia, 3 efectivo): ")
    // Convierte la entrada a entero (Int) o devuelve 'null' si no es un entero válido[cite: 20].
    val metodo = readln().toIntOrNull()

    // 'when' funciona como un selector múltiple según el valor de 'metodo'[cite: 10, 20].
    // Aquí 'when' se usa como expresión: devuelve un String y lo guarda en 'nombreMetodo'[cite: 7, 20].
    val nombreMetodo = when (metodo) {
        1 -> "Tarjeta"          // Si metodo vale 1, asigna "Tarjeta"[cite: 20].
        2 -> "Transferencia"    // Si metodo vale 2, asigna "Transferencia"[cite: 20].
        3 -> "Efectivo"         // Si metodo vale 3, asigna "Efectivo"[cite: 20].
        else -> "No especificado" // 'else' cubre cualquier otro número o 'null'[cite: 10, 20].
    }

    // En Kotlin, 'if' también puede devolver un valor directo[cite: 7, 9, 20].
    // Si 'importe >= 100.0', el descuento es 0.10 (10%); si no, es 0.0 (0%)[cite: 9, 20].
    val descuento = if (importe >= 100.0) 0.10 else 0.0

    // Calcula el precio final: si hay 10% de descuento, multiplica por (1 - 0.10) = 0.90[cite: 9, 20].
    val total = importe * (1 - descuento)

    // Dentro de comillas dobles, '$nombreMetodo' inserta el valor de la variable (interpolación)[cite: 45].
    println("Método: $nombreMetodo")

    // '%.2f' formatea el número decimal para que muestre exactamente 2 decimales[cite: 9, 20].
    println("Total: %.2f pesos".format(total))
}