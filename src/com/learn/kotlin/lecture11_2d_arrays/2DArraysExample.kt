package com.learn.kotlin.lecture11_2d_arrays

import java.util.*

/**
 * Defining 2D arrays in Java and Kotlin
 * Java => type[][] arrayName = new type[rows][columns];
 * Kotlin => val arrayName = Array(rows) { Array(columns) { 0 } }
 * In Kotlin we have to give default values if we are initializing arrays with constructor
 * So that compiler can determine type of the array
 */
private fun twoDimensionArrayExampleTakeInputFromUser() {
    val scanner = Scanner(System.`in`)
    print("Enter number of rows : ")
    val rows = scanner.nextInt()
    print("Enter number of columns : ")
    val columns = scanner.nextInt()
    val numbers = Array(rows) { Array(columns) { 0 } }

//    //More formatted way
//    for (i in 0..<rows) {
//        for (j in 0..<columns) {
//            print("Enter Row = ${i + 1} and Column = ${j + 1} number : ")
//            val number = scanner.nextInt()
//            numbers[i][j] = number
//        }
//    }
//
//    for (i in 0..<rows) {
//        for (j in 0..<columns) {
//            println("The number of Row = ${i + 1} and Column = ${j + 1} is ${numbers[i][j]}")
//        }
//    }

    for (i in 0..<rows) {
        for (j in 0..<columns) {
            numbers[i][j] = scanner.nextInt()
        }
    }

    for (i in 0..<rows) {
        for (j in 0..<columns) {
            print("${numbers[i][j]} ")
        }
        println()
    }
}

/**
 * Question 1: Take a matrix as input from the user. Search for a given number x and print its
 * indices at which it occurs
 */
private fun answerTakeInputFromUserAndSearchForGivenInput() {
    val scanner = Scanner(System.`in`)
    print("Enter number of rows : ")
    val rows = scanner.nextInt()
    print("Enter number of columns : ")
    val columns = scanner.nextInt()
    val numbers = Array(rows) { Array(columns) { 0 } }

    for (i in 0..<rows) {
        for (j in 0..<columns) {
            numbers[i][j] = scanner.nextInt()
        }
    }

    print("Enter the number you want to search in Array : ")
    val searchNumber = scanner.nextInt()


    //This search is known as linear search as we are checking each element
    //one by one
    outerLoop@ for (i in numbers.indices) {
        innerLoop@ for (j in numbers[i].indices) {
            if (numbers[i][j] == searchNumber) {
                println("The Searched number is available at ($i, $j) position")
                break@outerLoop // Exit from loop as work is completed
            }
        }
    }
}

/**
 * Question 1: Print the spiral order matrix as output for a given matrix of numbers.
 * 1 5 7 9 10 11
 * 6 10 12 13 20 21
 * 9 25 29 30 32 41
 * 15 55 59 63 68 70
 * 40 70 79 81 95 105
 */
private fun printSpiralOrderForMatrix() {
    val scanner = Scanner(System.`in`)
//    print("Enter number of rows : ")
//    val rows = scanner.nextInt()
//    print("Enter number of columns : ")
//    val columns = scanner.nextInt()
//    val matrix = Array(rows) { Array(columns) { 0 } }

//    for (i in 0..<rows) {
//        for (j in 0..<columns) {
//            matrix[i][j] = scanner.nextInt()
//        }
//    }

    val rows = 5
    val columns = 6
    val matrix = arrayOf(
        arrayOf(1, 5, 7, 9, 10, 11),
        arrayOf(6, 10, 12, 13, 20, 21),
        arrayOf(9, 25, 29, 30, 32, 41),
        arrayOf(15, 55, 59, 63, 68, 70),
        arrayOf(40, 70, 79, 81, 95, 105),
    )

    println("The Spiral Order Matrix is : ")
    var rowStart = 0
    var rowEnd: Int = rows - 1
    var colStart = 0
    var colEnd: Int = columns - 1

    //To print spiral order matrix
    while(rowStart <= rowEnd && colStart <= colEnd) {
        //1
        for(col in colStart .. colEnd) {
            print("${matrix[rowStart][col]} ")
        }
        rowStart++


        //2
        for(row in rowStart..rowEnd) {
            print("${matrix[row][colEnd]} ")
        }
        colEnd--


        //3
        for(col in colEnd downTo colStart) {
            print("${matrix[rowEnd][col]} ")
        }
        rowEnd--


        //4
        for(row in rowEnd downTo rowStart) {
            print("${matrix[row][colStart]} ")
        }
        colStart++

        println()
    }
}

/**
 * Question 2: For a given matrix of N x M, print its transpose.
 * Transpose means converting rows into columns and columns into rows
 */
private fun printTransposeOfMatrix() {
    val scanner = Scanner(System.`in`)
    print("Enter number of rows : ")
    val rows = scanner.nextInt()
    print("Enter number of columns : ")
    val columns = scanner.nextInt()
    val matrix = Array(rows) { Array(columns) { 0 } }

    for (i in 0..<rows) {
        for (j in 0..<columns) {
            matrix[i][j] = scanner.nextInt()
        }
    }

    println("The transpose is : ")

    //To print transpose
    for (j in 0..<columns) {
        for (i in 0..<rows) {
            print("${matrix[i][j]} ")
        }
        println()
    }

}
fun main() {
    printSpiralOrderForMatrix()
}