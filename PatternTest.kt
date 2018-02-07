object PatternTest {
    @JvmStatic
    fun main(args: Array<String>) {
        val book: Item = Book(100)
        val service: Item = Service(500)
        check(book.accept(Tax) == 0 && service.accept(Tax) == 50)
        check(book.accept(Export) == "book,100")
        check(service.accept(Export) == "service,500")
        println("Tests passed")
    }
}
