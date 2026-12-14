fun analyzeScores(scores: IntArray) {
    var sum = 0
    for (s in scores) {
        sum = sum + s
    }
    val average = sum.toDouble() / scores.size

    var above = 0
    var below = 0
    var equal = 0
    for (s in scores) {
        if (s > average) {
            above = above + 1
        } else if (s < average) {
            below = below + 1
        } else {
            equal = equal + 1
        }
    }
    println("Above average: $above")
    println("Below average: $below")
    println("Equal average: $equal")
}