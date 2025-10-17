open class Item(val name: String, val price: Int) {
    override fun toString(): String {
        return name
    }
}

class Noodles : Item("Noodles",10)

class Vegetables(vararg val toppings: String) : Item("Vegetables",5) // El vararg funciona como el *args en python o el NombreClase..nombreVariable en Java