package com.learn.kotlin.lecture4_loops

/**
 * Loops
 * 1. for
 * 2. while
 * 3. do while
 */

// In this basic approach it sis fine till the requirement is less
// think if it is asked to print 100 or 1000 times then writing this manually will not look good
// Here we need concept for loops
private fun printHelloWorldFor3Times() {
    println("Hello world")
    println("Hello world")
    println("Hello world")
}

private fun printHelloWorldFor3TimesWithForLoop() {
    for (index in 0..2) {
        println("Hello world")
    }
}

/**
 * Print numbers from 0 to 10
 */
private fun printNumbersFrom0To10() {
    for (index in 0..10) {
        print(index)
    }
}

/**
 * Print numbers from 0 to 10 with while loop
 */
private fun printNumbersFrom0To10WithWhile() {
    var index = 0
    while (index <= 10) {
        print(index)
        index++
    }
}

/**
 * Print numbers from 0 to 10 with do while loop
 */
private fun printNumbersFrom0To10WithDoWhile() {
    var index = 0
    do {
        print(index)
        index++
    } while (index <= 10)
}

/**
 * Print the sum of first n natural numbers while loop
 */
private fun sumOfNNaturalNumbersWithLoop(input: Int) {
    var index = 1
    var result = 0
    while (index <= input) {
        result += index
        index ++
    }
    println(result)
}

/**
 * Print the sum of first n natural numbers for loop
 */
private fun sumOfNNaturalNumbersWithForLoop(input: Int) {
    var result = 0
    for (index in 1 .. input) {
        result += index
    }
    println(result)
}

/**
 * Print the sum of first n natural with formula
 */
private fun sumOfNNaturalNumbersWithFormula(input: Int) {
    val sum = input * (input + 1) / 2
    println(sum)
}

/**
 * Print the table of a number input by user
 */
private fun printTableOfInputNumber(input: Int) {
    for (index in 1..10) {
        val formattedTable = "$input X $index = ${input * index}"
        println(formattedTable)
    }
}

/**
 * Homework Problems
 * 1. Print all even numbers till n.
 * Run
 * for(; ;) {
 *    System.out.println("Apna College");
 * }
 * loop on your system and analyze what happens. Try to think of the reason for the output produced.
 *
 * 3. Make a menu driven program. The user can enter 2 numbers, either 1 or 0.
 * If the user enters 1 then keep taking input from the user for a student’s marks(out of 100).
 * If they enter 0 then stop.
 * If he/ she scores :
 * Marks >=90 -> print “This is Good”
 * 89 >= Marks >= 60 -> print “This is also Good”
 * 59 >= Marks >= 0 -> print “This is Good as well”
 * 	Because marks don’t matter but our effort does.
 * (Hint : use do-while loop but think & understand why)
 *
 *
 * BONUS
 * Qs. Print if a number is prime or not (Input n from the user).
 * [In this problem you will learn how to check if a number is prime or not]
 *
 */

fun main() {
    printTableOfInputNumber(5)
}