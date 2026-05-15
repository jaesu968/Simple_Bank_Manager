fun doAllTheJob() {
    println("Working...")

    val firstJob = GlobalScope.launch {
        doLotsOfWork1() // 5 ms 
    }

    val secondjob = GlobalScope.launch {
        doLotsOfWork2() // 5 ms 
    }

    println("Finishing")
}