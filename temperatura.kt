fun main() {
    // 'listOf(...)' crea una lista de solo lectura con esos 5 números decimales[cite: 23, 52].
    val temperaturas = listOf(18.0, 21.5, 19.0, 24.0, 17.5)

    // Usamos 'var' porque estos valores SÍ van a cambiar conforme avancemos en el recorrido[cite: 23, 39].
    var suma = 0.0
    // Tomamos el primer elemento (índice 0) como punto de partida para comparar[cite: 23, 51].
    var maximo = temperaturas[0]
    var minimo = temperaturas[0]

    // Ciclo 'for': en cada vuelta, 'temperatura' toma el valor de un elemento de 'temperaturas'[cite: 12, 23].
    for (temperatura in temperaturas) {
        // Acumula la temperatura actual en 'suma' (equivale a: suma = suma + temperatura)[cite: 13, 23, 54].
        suma += temperatura

        // Si la temperatura actual es mayor que el máximo guardado hasta ahora, actualizamos 'maximo'[cite: 23, 55].
        if (temperatura > maximo) maximo = temperatura

        // Si la temperatura actual es menor que el mínimo guardado hasta ahora, actualizamos 'minimo'[cite: 23, 55].
        if (temperatura < minimo) minimo = temperatura
    }

    // '.size' indica cuántos elementos tiene la lista (en este caso, 5)[cite: 23, 51].
    val media = suma / temperaturas.size

    // Imprime cada indicador redondeado a 2 decimales[cite: 2, 23].
    println("Suma: %.2f °C".format(suma))
    println("Media: %.2f °C".format(media))
    println("Máximo: %.2f °C".format(maximo))
    println("Mínimo: %.2f °C".format(minimo))
}