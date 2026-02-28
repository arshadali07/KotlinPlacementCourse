package com.learn.kotlin.lecture5_patterns

/**
 * Question1: Print Pattern Solid Rectangle
 *      *****
 *      *****
 *      *****
 *      *****
 *  4 rows and 5 columns
 *  Analysis
 *  1. for (count in 1..4) {
 *          println("*****")
 *               or
 *          println("*")
 *          println("*")
 *          println("*")
 *          println("*")
 *          println("*")
 *     }
 *  In this above approach until we have small iteration it is quite easy do things this way
 *  but if someone requires any number and that can be over 100 or more than writing these many
 *  statements will not be good. for this we have to understand inner problem.
 *  So suppose we have to print 100 stars in each row then we will have to use another loop
 *    for (count in 1..100) {
 *         println("*")
 *    }
 *  This way we can solve inner problem now to repeat it n number of times we will nest this loop in outer loop
 *    for (count in 1..4) {
 *        for (innerCount in 1..100) {
 *             print("*")
 *        }
 *        println()
 *    }
 */

private fun printSolidRectanglePattern() {
    val n = 4
    val m = 5
    //Outer Loop
    for (count in 1..n) {
        //Inner Loop
        for (innerCount in 1..m) {
            print("*")
        }
        println()
    }
}

/**
 * Question2: Print Pattern Hollow Rectangle
 *      *****
 *      *   *
 *      *   *
 *      *****
 *  4 rows and 5 columns
 */

private fun printHollowRectangle() {
    val n = 4
    val m = 5
    //Outer Loop
    for (i in 1..n) {
        //Inner Loop
        for (j in 1..m) {
            //cell (i, j)
            if (i == 1 || j == 1 || i == n || j == m) {
                print("*")
            } else {
                print(" ")
            }
        }
        println()
    }
}

/**
 * Question3: Print Pattern Half Pyramid
 *  *
 *  **
 *  ***
 *  ****
 *  4 rows
 */

private fun printHalfPyramid() {
    val row = 4
    //Outer Loop
    for (i in 1..row) {
        //Inner Loop
        for (j in 1..i) {
            //cell (i, j)
            print("*")
        }
        println()
    }
}

/**
 * Question4: Print Pattern Inverted Half Pyramid
 *  ****
 *  ***
 *  **
 *  *
 *  4 rows
 */

private fun printInvertedHalfPyramid() {
    val row = 4
    //Outer Loop
    for (i in row downTo 1) {
        //Inner Loop
        for (j in 1..i) {
            //cell (i, j)
            print("*")
        }
        println()
    }
}

/**
 * Question5: Print Pattern Half Pyramid Rotated by 180 degree
 *     *
 *    **
 *   ***
 *  ****
 *  4 rows
 */

private fun printHalfPyramidRotated180Degree() {
    val row = 4
//    //With two inner loops
//    //Outer Loop
//    for (i in 1..row) {
//        //Inner Loop -> space print
//        for (j in 1 .. row - i) {
//            //cell (i, j)
//            print(" ")
//        }
//        //Inner Loop -> space print
//        for (j in 1 .. i) {
//            //cell (i, j)
//            print("*")
//        }
//        println()
//    }

    //With single inner loop
    //Outer Loop
    for (i in 1..row) {
        //Inner Loop
        for (j in row downTo 1) {
            //cell (i, j)
            if (j <= i) {
                print("*")
            } else {
                print(" ")
            }
        }
        println()
    }
}

/**
 * Question6: Print Pattern Half Pyramid with numbers
 *  1
 *  12
 *  123
 *  1234
 *  12345
 *  5 rows
 */

private fun printHalfPyramidWithNumbers() {
    val row = 5
    //Outer Loop
    for (i in 1..row) {
        //Inner Loop
        for (j in 1..i) {
            //cell (i, j)
            print("$j ")
        }
        println()
    }
}

/**
 * Question7: Print Pattern Inverted Half Pyramid with numbers
 *  1
 *  12
 *  123
 *  1234
 *  12345
 *  5 rows
 */

private fun printInvertedHalfPyramidWithNumbers() {
    val row = 5
//    //Apna college way
//    //Outer Loop
//    for (i in 1 .. row) {
//        //Inner Loop
//        for (j in 1..row - i + 1) {
//            //cell (i, j)
//            print("$j ")
//        }
//        println()
//    }
    //My way
    //Outer Loop
    for (i in row downTo 1) {
        //Inner Loop
        for (j in 1..i) {
            //cell (i, j)
            print("$j ")
        }
        println()
    }
}

/**
 * Question8: Print Pattern Floyd's Pyramid
 *  1
 *  2  3
 *  4  5  6
 *  7  8  9  10
 *  11 12 13 14 15
 *  5 rows
 */

private fun printFloydPyramid() {
    val row = 5
    //Outer Loop
    var sum = 1
    for (i in 1 .. row) {
        //Inner Loop
        for (j in 1..i) {
            //cell (i, j)
            print("$sum ")
            sum++
        }
        println()
    }
}

/**
 * Question9: Print Pattern 0-1 Pyramid
 *  1
 *  0  1
 *  1  0  1
 *  0  1  0  1
 *  1  0  1  0  1
 *
 *  5 rows
 */

private fun printBitsPyramid() {
    val row = 5
    //Outer Loop
    for (i in 1 .. row) {
        //Inner Loop
        for (j in 1..i) {
            //cell (i, j)
            if ((i + j) % 2 == 0) {
                print("1 ")
            } else {
                print("0 ")
            }
        }
        println()
    }
}

/**
 * Homework
 * 1. Print a solid rhombus.
 *        *****
 *       *****
 *      *****
 *     *****
 *    *****
 *
 * 2. Print a number pyramid.
 *           1
 *          2 2
 *         3 3 3
 *        4 4 4 4
 *       5 5 5 5 5
 *
 * 3. Print a palindromic number pyramid.
 *           1
 *         2 1 2
 *       3 2 1 2 3
 *     4 3 2 1 2 3 4
 *   5 4 3 2 1 2 3 4 5
 *
 */

/**
 * 1. Print a solid rhombus.
 *        *****
 *       *****
 *      *****
 *     *****
 *    *****
 */
private fun printSolidRhombus() {
    val row = 5
    //Apna college way
    //With two inner loops
    //Outer Loop
    for (i in 1..row) {
        //Inner Loop -> space print
        for (j in 1 .. row - i) {
            //cell (i, j)
            print(" ")
        }
        //Inner Loop -> space print
        for (j in 1 .. row) {
            //cell (i, j)
            print("*")
        }
        println()
    }

    //Find another way
}

/**
 * 2. Print a number pyramid.
 *           1
 *          2 2
 *         3 3 3
 *        4 4 4 4
 *       5 5 5 5 5
 */
private fun printANumberPyramid() {
    val row = 5
    //Apna college way
    //With two inner loops
    //Outer Loop
    for (i in 1..row) {
        //Inner Loop -> space print
        for (j in 1 .. row - i) {
            //cell (i, j)
            print(" ")
        }
        //Inner Loop -> space print
        for (j in 1 .. i) {
            //cell (i, j)
            print("$i ")
        }
        println()
    }

    //Find another way
}

/**
 * 3. Print a palindromic number pyramid.
 *           1
 *         2 1 2
 *       3 2 1 2 3
 *     4 3 2 1 2 3 4
 *   5 4 3 2 1 2 3 4 5
 */
private fun printAPalindromicNumberPyramid() {
    val n = 5
    //Apna college way
    //With two inner loops
    //Outer Loop
    for (i in 1..n) {
        //Inner Loop -> space print
        for (j in 1 .. n - i) {
            //cell (i, j)
            print(" ")
        }
        //Inner Loop -> space print
        for (j in i downTo 1) {
            //cell (i, j)
            print("$j")
        }
        for (j in 2 .. i) {
            print("$j")
        }
        println()
    }
}

fun main() {
    printAPalindromicNumberPyramid()
}