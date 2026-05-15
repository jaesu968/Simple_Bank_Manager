interface MyInterface {
    fun print()
    val amount: Int
}

// Write the correct class here

class Printer(base: MyInterface) : MyInterface by base {
    override fun print() {
        for (i in 1..(amount + 2)) print("*")
    }
}

fun main() {

    // Your code here
    val p = //?

    // Do not change the code below
    p.print()
}