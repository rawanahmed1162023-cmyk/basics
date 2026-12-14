fun calculateEven(numbers: IntArray): Int {
    var sum = 0
    for (n in numbers) {
        if (n % 2 == 0) {
            sum = sum + n
        }
    }
    return sum
}