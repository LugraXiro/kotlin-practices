import kotlinx.coroutines.flow.Flow

/*
    Enunciado: Crea un Flow que genere números del 1 al 100, filtre los pares,
    los eleve al cuadrado, tome solo los 10 primeros y los colecte mostrándolos por pantalla.
    Requisitos:

    Usar Flow con operadores (filter, map, take).
    Añadir delays para simular procesamiento.
    Mostrar el progreso.
 */
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun main() = runBlocking{
    (1..100).asFlow()
    .onEach { delay(100)}
    .filter {
        println("Filtro: $it")
        it % 2 == 0
    }
    .map {
        println("Elevado: $it")
        it * it
    }
    .take(10)
    .collect {
        println("Resultado: $it")
    }
}
