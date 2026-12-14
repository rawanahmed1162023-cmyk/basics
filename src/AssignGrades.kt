fun assignGrades(scores: IntArray) {
    var best = scores[0]
    for (i in 1 until scores.size) {
        if (scores[i] > best) {
            best = scores[i]
        }
    }
    for (i in 0 until scores.size) {
        var grade = "F"
        if (scores[i] >= best - 10) {
            grade = "A"
        } else if (scores[i] >= best - 20) {
            grade = "B"
        } else if (scores[i] >= best - 30) {
            grade = "C"
        } else if (scores[i] >= best - 40) {
            grade = "D"
        }
        println("Student ${i + 1} score is ${scores[i]} and grade is $grade")
    }
}