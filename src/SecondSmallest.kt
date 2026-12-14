fun getSecondSmallest(numbers: IntArray): Int {
    var smallest = Int.MAX_VALUE
    var second = Int.MAX_VALUE
    for (n in numbers) {
        if (n < smallest) {
            second = smallest
            smallest = n
        } else if (n < second && n != smallest) {
            second = n
        }
    }
    return second
}