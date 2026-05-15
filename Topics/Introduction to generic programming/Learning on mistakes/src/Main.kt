class Container<T>(t: T) {
    var value = t
}

fun main() {
    val container = Container<>()
    println(container.value)

}