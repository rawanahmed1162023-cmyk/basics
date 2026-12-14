fun containsValue(numbers: IntArray, target: Int) {
    var found = false
    for (n in numbers) {
        if (n == target) {
            found = true
        }
    }
    if (found) {
        println("Yes")
    } else {
        println("No")
    }
}