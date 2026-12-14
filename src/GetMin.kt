fun getMin(numbers: IntArray): Int {
    var min = numbers[0]
    for (i in 1 until numbers.size) {
        if (numbers[i] < min) {
            min = numbers[i]
        }
    }
    return min
}