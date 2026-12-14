fun getDistinctNumbers(numbers: IntArray) {
    val distinct = mutableListOf<Int>()
    for (n in numbers) {
        if (!distinct.contains(n)) {
            distinct.add(n)
        }
    }
    println("The number of distinct numbers is ${distinct.size}")
    print("The distinct numbers are: ")
    for (n in distinct) {
        print("$n ")
    }
    println()
}