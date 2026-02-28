package com.learn.kotlin.lecture7_functions_and_methods

import java.util.Scanner
import kotlin.math.sqrt

/**
 * Question1 - Print a given name in function
 */

private fun printAGivenName(name: String) {
    println("Hello $name")
}

/**
 * Question2 - Make a function to add 2 numbers and return their sum
 */

private fun calculateSum(num1: Int, num2: Int): Int {
    return num1 + num2
}

/**
 * Question3 - Make a function to multiply 2 numbers and return their product
 */

private fun calculateProduct(num1: Int, num2: Int): Int {
    return num1 * num2
}

/**
 * Question4 - Make a function to find factorial of a number
 *      n! = n * (n -1) * (n - 2) * (n - 3) * .... * 1
 *      0! = 1
 *      1! = 1
 *      2! = 2 * 1 => 2
 *      3! = 3 * 2 * 1 => 6
 *      4! = 4 * 3 * 2 * 1 => 24
 *      5! = 5 * 4 * 3 * 2 * 1 => 120
 */

private fun findFactorial(number: Int): Int {
    if (number < 0) return 0
    var factorial = 1
    for (i in number downTo 1) {
        factorial *= i
    }
    return factorial
}

/**
 * 1.Make a function to check if a number is prime or not.
 * 2.Make a function to check if a given number n is even or not.
 * 3.Make a function to print the table of a given number n.
 * 4.Read about Recursion.
 *
 */

/**
 * Question5 - Make a function to check if a number is prime or not.
 */

private fun isPrime(number: Int): Boolean {
    // Numbers less than or equal to 1 are not prime
    if (number <= 1) {
        return false
    }
    // 2 is the only even prime number
    if (number == 2) {
        return true
    }
    // Even numbers greater than 2 are not prime
    if (number % 2 == 0) {
        return false
    }

    // Check for divisibility by odd numbers up to the square root of n
    // If n has a divisor greater than its square root, it must also have a divisor smaller than its square root.
    val limit = sqrt(number.toDouble()).toInt()
    for (i in 3..limit step 2) { // Start from 3 and increment by 2 to check only odd numbers
        if (number % i == 0) {
            return false // Found a divisor, so it's not prime
        }
    }
    return true // No divisors found, so it's prime
}

/**
 * Question5 - Make a function to check if a given number n is even or not.
 */

private fun isEven(number: Int): Boolean {
    return number % 2 == 0
}

/**
 * Question6 - Make a function to print the table of a given number n.
 */

private fun printTableOfNumber(number: Int) {
    for (index in 1..10) {
        println("$number X $index = ${number * index}")
    }
}

/**
 * Question5 - Read about Recursion.
 * Find Factorial using recursion
 */

private fun findFactorialUsingRecursion(number: Int): Int {
    if (number <= 1) return 1
    val result = number * findFactorial(number - 1)
    return result
}

fun main() {
    println(findFactorialUsingRecursion(3))
}