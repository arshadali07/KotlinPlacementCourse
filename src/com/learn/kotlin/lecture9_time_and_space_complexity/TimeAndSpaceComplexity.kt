package com.learn.kotlin.lecture9_time_and_space_complexity

import java.util.Scanner

/**
 * Time Complexity
 * Relation between Input Size & Running Time (Operations)
 */

/**
 * 1. Time Complexity
 *    It is direct proportional to Input
 *    So in below question input is "n" and it is running "n" times
 *    So we can say here it is a linear relation
 *
 *    It can be of three scenarios
 *    1. BEST CASE
 *    2. AVERAGE CASE
 *    2. WORST CASE
 *
 *    Question: Find all scenarios of Time Complexity in this example
 *              Numbers: { 1, 2, 3, 4, 5 }
 *              Search for 1
 *
 *    1. BEST CASE = Ω(1) => As the list is sorted so we will get in first element.
 *    2. AVERAGE CASE = θ((n + 1) / 2) => It can be in any position so every position average is taken.
 *    2. WORST CASE = O(n) => It will always be at end a linear time will be required.
 *
 *    So for coding we always try to find WORST CASE time so that ww can get assured that this is the worst
 *    case time that will take to run our code and if we find out this then we can later improve this.
 */
private fun analyzeFirstQuestionTimeComplexity() { //Time Complexity O(n)
    val scanner = Scanner(System.`in`)
    val n = scanner.nextInt()

    for (i in 0..n) {
        println("Operate..")
    }
}

/**
 * Question: 2
 * Now here we know for every operation Outer Loop will run "n" times and
 *  for every "n" operation of Outer Loop Inner Loop will run "n" times
 *  So here the WORST Time Complexity is = O(n²)
 */
private fun analyzeSecondQuestionTimeComplexity() {
    val scanner = Scanner(System.`in`)
    val n = scanner.nextInt()

    //Outer Loop
    for (i in 0..n) {
        //Inner Loop
        for (j in 0..n) {
            println("Operate..") //Nested Loops
        }
    }
}

/**
 * Question: 3
 * Now here we know for every operation Outer Loop will run "n" times and
 *  for every "n" operation of Outer Loop Inner Loop will run "m" times
 *  So here the WORST Time Complexity is = O(n*m)
 */
private fun analyzeThirdQuestionTimeComplexity() {
    val scanner = Scanner(System.`in`)
    val n = scanner.nextInt()
    val m = scanner.nextInt()

    //Outer Loop
    for (i in 0..n) { // n times
        //Inner Loop
        for (j in 0..m) { // m times
            println("Operate..") //Nested Loops
        }
    }
}

/**
 * Question: 4
 * Now here we know for every operation First Loop will run "n" times and
 *  for every operation of Second Loop will run "m" times
 *  So here the WORST Time Complexity is = O(n+m)
 *  But if the value of n or m is 2 and 3 then it won't matter
 *  But if n = 10⁶ and m = 2 then here we can assume the m value is negligible in front
 *  of n
 *  So we can say the WORST Time Complexity can also be = O(n)
 */
private fun analyzeFourthQuestionTimeComplexity() {
    val scanner = Scanner(System.`in`)
    val n = scanner.nextInt()
    val m = scanner.nextInt()

    for (i in 0..n) { // n times
        println("Operate..")
    }
    for (j in 0..m) { // m times
        println("Operate..")
    }
}

/**
 * Question: 5
 * Compare:     O(n)      O(n²)      O(n³)
 *  n = 1        1          1          1
 *  n = 2        2          4          8
 *  n = 3        3          9          27
 *    .          .          .          .
 *    .          .          .          .
 *    .          .          .          .
 *    .          .          .          .
 *  n = 10⁵     10^5       10^10      10^30
 *
 *  In the above example we can O(n) is taking less time then other
 */


/**
 * Question: 1
 * Space Complexity
 * Here in below code Space Complexity is not much as it stays constant.
 */
private fun analyzeSpaceComplexity() {
    val scanner = Scanner(System.`in`)
    val n = scanner.nextInt()

    //Outer Loop
    for (i in 0..n) {
        println("Operate..") //Nested Loops
    }
}