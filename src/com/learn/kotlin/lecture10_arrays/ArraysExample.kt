package com.learn.kotlin.lecture10_arrays

import java.util.Scanner

private fun arrayExampleWithoutDefiningElements() {
    val marks = Array(3) { 0 }
    marks[0] = 97 //Phy
    marks[1] = 98 //Chem
    marks[2] = 95 //Eng
    println(marks)
    println(marks[0])
    println(marks[1])
    println(marks[2])

    println()

    for (i in marks.indices) {
        println(marks[i])
    }
}

private fun arrayExampleWithDefiningElements() {
    val marks = arrayOf(97, 98, 95)
    println(marks)
    println(marks[0])
    println(marks[1])
    println(marks[2])

    println()

    for (i in marks.indices) {
        println(marks[i])
    }
}

private fun arrayExampleTakeInputFromUser() {
    val scanner = Scanner(System.`in`)
    print("Enter size of the array : ")
    val size = scanner.nextInt()
    val numbers = Array(size) { 0 }
    for (i in numbers.indices) {
        print("Enter ${i + 1} number : ")
        val number = scanner.nextInt()
        numbers[i] = number
    }

    for (i in numbers.indices) {
        val formatter = when (i) {
            0 -> "st"
            1 -> "nd"
            2 -> "rd"
            else -> "th"
        }
        println("The ${i + 1}$formatter Element is ${numbers[i]}")
    }
}

/**
 * Question 1: Take an array as input from the user. Search for a given number x and print its
 * index at which it occurs
 */
private fun answerTakeInputFromUserAndSearchForGivenInput() {
    val scanner = Scanner(System.`in`)
    print("Enter size of the array : ")
    val size = scanner.nextInt()
    val numbers = Array(size) { 0 }
    for (i in numbers.indices) {
        print("Enter ${i + 1} number : ")
        val number = scanner.nextInt()
        numbers[i] = number
    }

    print("Enter the number you want to search in Array : ")
    val searchNumber = scanner.nextInt()


    //This search is known as linear search as we are checking each element
    //one by one
    for (i in numbers.indices) {
        val formatter = when (i) {
            0 -> "st"
            1 -> "nd"
            2 -> "rd"
            else -> "th"
        }
        if (numbers[i] == searchNumber) {
            println("The Searched number is available at ${i + 1}$formatter position")
            break // Exit from loop as work is completed
        }
    }
}

/**
 * Question 2: Take an array of names as input from the user and print them on the screen.
 */
private fun answerTakeInputFromUserAndPrintThemOnScreen() {
    val scanner = Scanner(System.`in`)
    print("Enter size of the array : ")
    val size = scanner.nextInt()
    val numbers = Array(size) { 0 }
    for (i in numbers.indices) {
        print("Enter ${i + 1} number : ")
        val number = scanner.nextInt()
        numbers[i] = number
    }

    for (i in numbers.indices) {
        val formatter = when (i) {
            0 -> "st"
            1 -> "nd"
            2 -> "rd"
            else -> "th"
        }
        println("The ${i + 1}$formatter Element is ${numbers[i]}")
    }
}

/**
 * Question 3: Find the maximum & minimum number in an array of integers.
 * [HINT : Read about Integer.MIN_VALUE & Integer.MAX_VALUE in Java]
 */
private fun findMaximumAndMinimumNumberInArray() {
    val scanner = Scanner(System.`in`)
    print("Enter size of the array : ")
    val size = scanner.nextInt()
    val numbers = Array(size) { 0 }
    for (i in numbers.indices) {
        print("Enter ${i + 1} number : ")
        val number = scanner.nextInt()
        numbers[i] = number
    }

    var max = Int.MIN_VALUE
    var min = Int.MAX_VALUE
    for (i in numbers.indices) {
        if(numbers[i] < min) {
            min = numbers[i]
        }
        if(numbers[i] > max) {
            max = numbers[i]
        }

    }
    println("Largest number is : $max");
    println("Smallest number is : $min");
}

/**
 * Question 4: Take an array of numbers as input and check if it is an array sorted in ascending order.
 * Eg : { 1, 2, 4, 7 } is sorted in ascending order.
 *      {3, 4, 6, 2} is not sorted in ascending order.
 *
 */
private fun takeAnArrayAsInputAndCheckIfAscendingSorted() {
    val scanner = Scanner(System.`in`)
    print("Enter size of the array : ")
    val size = scanner.nextInt()
    val numbers = Array(size) { 0 }
    for (i in numbers.indices) {
        print("Enter ${i + 1} number : ")
        val number = scanner.nextInt()
        numbers[i] = number
    }

    var isAscending = true

    for (i in numbers.indices) { // NOTICE numbers.length - 1 as termination condition
        if (i < numbers.size - 1 && numbers[i] > numbers[i + 1]) { // This is the condition for descending order
            isAscending = false;
        }
    }


    if (isAscending) {
        println("The array is sorted in ascending order");
    } else {
        println("The array is not sorted in ascending order");
    }
}

fun main() {
    findMaximumAndMinimumNumberInArray()
}