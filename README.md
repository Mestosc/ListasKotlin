# 📝 Listas en Kotlin

Aquí hablaremos de cómo se usan las listas en Kotlin, aunque esto también puede aplicar para los `map` (como los diccionarios de Python) y los `set`.

-   **Mutable** ✏️: `mutableListOf()` - ¡Puedes cambiarla! Añadir, eliminar o modificar sus elementos.
-   **Inmutable** 🔒: `listOf()` - Una vez creada, no puedes cambiarla. Es de solo lectura.

Este formato se aplica igualmente a `map` y `set`.

Pero, ¿cuál es la diferencia real entre una lista mutable y una inmutable? ❓

Piénsalo así: una lista `listOf()` es como una foto 🖼️, una vez la tienes, no puedes cambiar lo que hay en ella. En cambio, una `mutableListOf()` es como una pizarra blanca 칠판, puedes añadir nuevas ideas, borrar otras y cambiarlo todo cuando quieras.

## 🚶‍♂️ Recorrer Listas

Para ver los elementos de una lista, puedes recorrerla de varias formas.

### Bucle `for` convencional
```kotlin
val nombres = listOf("Oscar", "Juan")
for (nombre in nombres) {
    println(nombre)
}
```

### Método `forEach`
Puedes usar el método `forEach` que recibe una lambda para un estilo más funcional, aunque bueno tiene ciertos matices el hacerlo de esta manera.
```kotlin
val nombres = listOf("Oscar", "Juan")
nombres.forEach { nombre -> println(nombre) }
```

## ✏️ Modificar Listas Mutables

Las listas mutables (`mutableListOf`, `mutableSet`, `mutableMap`) te permiten usar métodos para cambiar su contenido.

```kotlin
// Creamos una lista mutable de Strings
val nombres: MutableList<String> = mutableListOf()

// Añadimos elementos
nombres.add("Oscar")
nombres.add("Juan")

println(nombres) // Salida: [Oscar, Juan]

// Eliminamos un elemento
nombres.remove("Juan") // Esto elimina "Juan"

println(nombres) // Salida: [Oscar]
```

¡Y eso es todo! La clave es elegir el tipo de lista según si necesitas modificarla o no después de crearla. 🚀
