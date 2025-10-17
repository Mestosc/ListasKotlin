//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
   val nombres = listOf("Oscar","Daniel","Persona")
//    for (nombre in nombres) {
//        println(nombre)
//    }
    println(nombres[1])
    println(nombres.last())
    println("Contiene Oscar? ${nombres.contains("Oscar")}")
    val dioses = mutableListOf("Yahve","Ala","Odin","Thor")
    dioses.add("Zeus")
    dioses.add("Hera")
    dioses.remove("Ala")
    println("-------DIOSES------")
    dioses.forEach { dios -> println(dios) }
    println("Dios de bonificacion ${dioses.add("Dionisio")}") // El metodo add devuelve un booleano si se añadio lo muestra así

}