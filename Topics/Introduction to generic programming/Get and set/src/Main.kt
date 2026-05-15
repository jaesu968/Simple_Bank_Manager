data class QuizBox<T>(val hiddenItem: T) {
    var isChanged = false
    var item: T = hiddenItem
        // implement methods
        get() {}
        set(value) {}
}