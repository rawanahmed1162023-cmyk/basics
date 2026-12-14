fun countGeneral(numbers: IntArray) {
    for (i in 0 until numbers.size) {
        var count = 0
        for (j in 0 until numbers.size) {
            if (numbers[i] == numbers[j]) {
                count = count + 1
            }
        }
        var seen = false
        for (k in 0 until i) {
            if (numbers[k] == numbers[i]) {
                seen = true
            }
        }
        if (!seen) {
            println("${numbers[i]}->$count")
        }
    }
}