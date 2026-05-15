fun main() = runBlocking(Dispatchers.Default) {
    println("Started in " + coroutineContext[CoroutineDispatcher])

    // `loadData()` function is already defined for you
    // make it run in an appropriate thread pool here
    // don't modify the prints

    println("Finished in " + coroutineContext[CoroutineDispatcher])
}