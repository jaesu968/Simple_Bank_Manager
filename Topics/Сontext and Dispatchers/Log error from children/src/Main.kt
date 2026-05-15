// Define a proper scope here
// Don't ignore the error only log them
// val mainScope = 

suspend fun main() {
    // we load data in the main scope
    // make the scope log errors thrown by `loadData`
    // no need to modify this code
    mainScope.loadData("http://url1").join()
    mainScope.loadData("http://url2").join()
}