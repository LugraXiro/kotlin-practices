import kotlinx.coroutines.channels.Channel

/*
    Enunciado: Implementa un sistema de logging que registre eventos desde múltiples corrutinas de forma thread-safe
    usando Channel. Requisitos:

    Usar Channel para enviar eventos de log.
    Una corrutina dedicada procesa y escribe los logs.
    Simular 10 trabajadores que generan logs.
 */

fun main() {
    val channel = Channel<Trabajador>(10)
}

class Trabajador(){

}

