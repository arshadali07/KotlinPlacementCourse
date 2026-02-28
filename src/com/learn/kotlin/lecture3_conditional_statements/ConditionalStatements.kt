package com.learn.kotlin.lecture3_conditional_statements

import java.util.Scanner

/**
 * conditional Statements
 * 1. if, else
 * 2. else if
 * 3. when (switch)
 * 4. break
 */

private fun checkIfUserIsAdult() {
    val scanner = Scanner(System.`in`)
    print("Enter your age ")
    val age = scanner.nextInt()
    val message = if (age >= 18) "Adult" else "Not Adult"
    println("You are $message")
}

private fun checkIfInputIsEvenOrOdd() {
    val scanner = Scanner(System.`in`)
    print("Enter your number ")
    val number = scanner.nextInt()
    val message = if (number % 2 == 0) "Even" else "Odd"
    println("The number is $message")
}

private fun checkNumberWhichIsGreater() {
    val scanner = Scanner(System.`in`)
    print("Enter first number ")
    val number1 = scanner.nextInt()
    print("Enter second number ")
    val number2 = scanner.nextInt()
    val message =
        if (number1 == number2) "Both numbers are Equal"
        else if (number1 > number2) "First number greater"
        else "First number is lesser"

    println(message)
}

//In this approach checking button in each statement is redundant so in kotlin we have `when`
private fun showGreetingsWithInput() {
    val scanner = Scanner(System.`in`)
    print("Enter button ")
    val button = scanner.nextInt()
    val message =
        if (button == 1) "Hello"
        else if (button == 2) "Namaste"
        else if (button == 3) "Bonjour"
        else "Invalid Button"
    println(message)
}

private fun showGreetingsWithInputWithWhen() {
    val scanner = Scanner(System.`in`)
    print("Enter button ")
    val button = scanner.nextInt()
    val message =
        when (button) {
            1 -> "Hello"
            2 -> "Namaste"
            3 -> "Bonjour"
            else -> "Invalid Button"
        }
    println(message)
}

/**
 * Make a calculator
 *  /**
 *  * 1 -> +
 *  * 2 -> -
 *  * 3 -> *
 *  * 4 -> /
 *  * 5 -> %
 *  */
 */

fun main() {
    showGreetingsWithInputWithWhen()
}