package com.learn.kotlin.lecture8_revision_till_lecture7

import java.util.Scanner

/**
 * Revision questions
 * 1.Enter 3 numbers from the user & make a function to print their average.
 * 2.Write a function to print the sum of all odd numbers from 1 to n.
 * 3.Write a function which takes in 2 numbers and returns the greater of those two.
 * 4.Write a function that takes in the radius as input and returns the circumference of a circle.
 * 5.Write a function that takes in age as input and returns if that person is eligible to vote or not. A person of age > 18 is eligible to vote.
 * 6.Write an infinite loop using do while condition.
 * 7.Write a program to enter the numbers till the user wants and at the end it should display the count of positive, negative and zeros entered.
 * 8.Two numbers are entered by the user, x and n. Write a function to find the value of one number raised to the power of another i.e. xn.
 * 9.Write a function that calculates the Greatest Common Divisor of 2 numbers. (BONUS)
 * 10.Write a program to print Fibonacci series of n terms where n is input by user : 0 1 1 2 3 5 8 13 21 .....
 *    In the Fibonacci series, a number is the sum of the previous 2 numbers that came before it.
 *    (BONUS)
 */

/**
 * 1.Enter 3 numbers from the user & make a function to print their average.
 */
private fun printAverageOfGivenInputNumbers(rangeOfInputs: Int) {
    val scanner = Scanner(System.`in`)
    var sum = 0
    for (index in 1..rangeOfInputs) {
        print("Enter $index number : ")
        sum += scanner.nextInt()
    }
    val average = sum.toFloat() / rangeOfInputs
    println("Average of all numbers is : $average")
}

/**
 * 2.Write a function to print the sum of all odd numbers from 1 to n.
 */
private fun printSumOfAllOddNumbersBetween1ToN(n: Int) {
    var sum = 0
    for (index in 1..n) {
        if (index % 2 != 0) sum += index
    }
    println("The sum of all odd numbers is : $sum")
}

/**
 * 3.Write a function which takes in 2 numbers and returns the greater of those two.
 */
private fun printGreaterNumber(m: Int, n: Int) {
    val message = if (m > n) "$m is greater than $n"
    else "$n is greater than $m"
    println(message)
}

/**
 * 4.Write a function that takes in the radius as input and returns the circumference of a circle.
 */
private fun printCircumferenceOfACircle(radius: Float) {
    val circumference = 2 * (22f / 7f) * radius //2 * PI * r
    println(circumference)
}

/**
 * 5.Write a function that takes in age as input and returns if that person is eligible to vote or not.
 *   A person of age > 18 is eligible to vote.
 */
private fun printEligibleVoter(age: Int) {
    val message = if (age > 18) "You are allowed to vote"
    else "You are not allowed to vote"
    println(message)
}

/**
 * 6.Write an infinite loop using do while condition.
 */
private fun infiniteLoopUsingDoWhile() {
    do {
        println("Infinite Loop.....")
    } while (true)
}

/**
 * 7.Write a program to enter the numbers till the user wants and at
 *   the end it should display the count of positive, negative and zeros entered.
 */
private fun programToEnterNumberUserWantsToAdd(numbersRange: Int) {
    val scanner = Scanner(System.`in`)
    var positive = 0
    var negative = 0
    var zeroes = 0
    for (index in 1..numbersRange) {
        print("Enter $index number : ")
        val input = scanner.nextInt()
        when {
            input == 0 -> zeroes++
            input > 0 -> positive++
            else -> negative++
        }
    }
    println("Positive Count = $positive, Negative Count = $negative, Zeroes Count = $zeroes")
}

/**
 * 8.Two numbers are entered by the user, x and n.
 *   Write a function to find the value of one number raised to the power of another i.e. xn.
 */
private fun powerOfXN(x: Int, n: Int) {
    var sum = x
    for (index in 1..<n) {
       sum *= x
    }
    println("The power value of X pow n : $sum")
}

/**
 * 9.Write a function that calculates the Greatest Common Divisor of 2 numbers. (BONUS)
 */
private fun findGreatestCommonDivisor(m: Int, n: Int) {
    var num1 = m
    var num2 = n

    while (num2 != 0) {
        val temp = num2
        num2 = num1 % num2
        num1 = temp
    }
    println("The GCD : $num1")
}

/**
 * 10.Write a program to print Fibonacci series of n terms where n is input by user : 0 1 1 2 3 5 8 13 21 .....
 *    In the Fibonacci series, a number is the sum of the previous 2 numbers that came before it.
 *    (BONUS)
 */
private fun fibonacciSeries(range: Int) {
    var prev = 0
    var current = 1
    for (index in 0..range) {
        print("$prev ")
        val sum = prev + current
        prev = current
        current = sum
    }
}

fun main() {
    fibonacciSeries(10)
}