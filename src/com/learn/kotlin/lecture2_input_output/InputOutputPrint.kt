package com.learn.kotlin.lecture2_input_output

import java.util.Scanner

class InputOutputPrint {
}

/**
 * Question1 :- Print this pattern
 *  *
 *  **
 *  ***
 *  ****
 */

//Output
private fun printQuestionFirstPattern() {
    println("*")
    println("**")
    println("***")
    println("****")
}

private fun printQuestionFirstPatternWithOnePrintStatement() {
    println("*\n**\n***\n****")
}


//Input
private fun takeNameInput() {
    val scanner = Scanner(System.`in`)
//    val name = scanner.next() // Single Word before space
    val name = scanner.nextLine() // Multiple words
    println("Your name: $name")
}

/**
 * Question2:- Take input a and b two numbers and print their sum
 */
private fun takeInputTwoNumbersAndPrintTheirSum() {
    val scanner = Scanner(System.`in`)
    print("Enter first number ")
    val number1 = scanner.nextInt()
    print("Enter second number ")
    val number2 = scanner.nextInt()
    val result = number1 + number2
    print("The sum is = $result")
}
fun main() {
    takeInputTwoNumbersAndPrintTheirSum()
}

