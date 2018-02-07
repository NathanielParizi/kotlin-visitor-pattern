interface Visitor<T> {
    fun visit(book: Book): T
    fun visit(service: Service): T
}
interface Item { fun <T> accept(visitor: Visitor<T>): T }
data class Book(val cents: Int) : Item {
    override fun <T> accept(visitor: Visitor<T>) = visitor.visit(this)
}
data class Service(val cents: Int) : Item {
    override fun <T> accept(visitor: Visitor<T>) = visitor.visit(this)
}
object Tax : Visitor<Int> {
    override fun visit(book: Book) = 0
    override fun visit(service: Service) = service.cents / 10
}
object Export : Visitor<String> {
    override fun visit(book: Book) = "book," + book.cents
    override fun visit(service: Service) = "service," + service.cents
}

fun main() {
    val item: Item = Service(500)
    println(item.accept(Export))
    println(item.accept(Tax))
}
