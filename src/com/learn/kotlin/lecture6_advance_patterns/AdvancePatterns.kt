package com.learn.kotlin.lecture6_advance_patterns

/**
 * Question10: Print Pattern Butterfly
 *      *      *
 *      **    **
 *      ***  ***
 *      ********
 *      ********
 *      ***  ***
 *      **    **
 *      *      *
 */
private fun printButterflyPattern() {
    val n = 5
    //Upper half
    //Outer Loop
    for (i in 1..n) {
        //Inner Loop For initial Stars
        for (j in 1..i) {
            //cell (i, j)
            print("*")
        }
        //Inner Loop For Spaces
        for (j in 1..(2 * (n - i))) {
            //cell (i, j)
            print(" ")
        }
        //Inner Loop For Ending Stars
        for (j in 1..i) {
            //cell (i, j)
            print("*")
        }
        println()
    }
    //Lower half
    //Outer Loop
    for (i in n downTo 1) {
        //Inner Loop For initial Stars
        for (j in 1..i) {
            //cell (i, j)
            print("*")
        }
        //Inner Loop For Spaces
        for (j in 1..(2 * (n - i))) {
            //cell (i, j)
            print(" ")
        }
        //Inner Loop For Ending Stars
        for (j in 1..i) {
            //cell (i, j)
            print("*")
        }
        println()
    }
}

/**
 * Question11. Print a solid rhombus.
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
}

/**
 * Question12. Print a number pyramid.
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
}

/**
 * Question13. Print a palindromic number pyramid.
 *          1
 *         212
 *        32123
 *       4321234
 *      543212345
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
        //Inner Loop -> First Half
        for (j in i downTo 1) {
            //cell (i, j)
            print("$j")
        }
        //Inner Loop -> Second Half
        for (j in 2 .. i) {
            print("$j")
        }
        println()
    }
}

/**
 * Question14. Print a Diamond Pattern.
 *          *
 *         ***
 *        *****
 *       *******
 *       *******
 *        *****
 *         ***
 *          *
 */
private fun printADiamond() {
    val n = 4
    //Upper Half
    //Outer Loop
    for (i in 1..n) {
        //Inner Loop -> space print
        for (j in 1 .. n - i) {
            //cell (i, j)
            print(" ")
        }
        //Inner Loop -> First Half
        for (j in 1..((2 * i) - 1)) {
            //cell (i, j)
            print("*")
        }
        println()
    }

    //Lower Half
    //Outer Loop
    for (i in n downTo 1) {
        //Inner Loop -> space print
        for (j in 1 .. n - i) {
            //cell (i, j)
            print(" ")
        }
        //Inner Loop -> First Half
        for (j in 1..((2 * i) - 1)) {
            //cell (i, j)
            print("*")
        }
        println()
    }
}

/***
 * 1. Print a hollow Butterfly.
 *      *      *
 *      **    **
 *      * *  * *
 *      *  **  *
 *      *  **  *
 *      * *  * *
 *      **    **
 *      *      *
 *
 * 2.Print a hollow Rhombus.
 *          *****
 *         *   *
 *        *   *
 *       *   *
 *      *****
 * 3.Print Pascal’s Triangle.
 *          1
 *         1 1
 *        1 2 1
 *       1 3 3 1
 *      1 4 6 4 1
 * 4.Print half Pyramid.
 *          1
 *         1 2
 *        1 2 3
 *       1 2 3 4
 *      1 2 3 4 5
 * 5.Print Inverted Half Pyramid.
 *      11111
 *      222
 *      33
 *      4
 *
 */

/**
 *  * 1. Print a hollow Butterfly.
 *  *      *        *
 *  *      **      **
 *  *      * *    * *
 *  *      *  *  *  *
 *  *      *   **   *
 *  *      *   **   *
 *  *      *  *  *  *
 *  *      * *    * *
 *  *      **      **
 *  *      *        *
 */

private fun printHollowButterFly() {
    val n = 5
    //Upper half
    //Outer Loop
    for (i in 1..n) {
        //Inner Loop For initial Stars
        for (j in 1..i) {
            //cell (i, j)
            if (j == 1 || j == i) {
                print("*")
            } else {
                print(" ")
            }
        }

        //Inner Loop For Spaces - First Half
        for (j in 1..(2 * (n - i))) {
            //cell (i, j)
            print(" ")
        }

        //Inner Loop For Ending Stars
        for (j in 1..i) {
            //cell (i, j)
            if (j == 1 || j == i) {
                print("*")
            } else {
                print(" ")
            }
        }
        println()
    }

    //Lower half
    //Outer Loop
    for (i in n downTo 1) {
        //Inner Loop For initial Stars
        for (j in 1..i) {
            //cell (i, j)
            if (j == 1 || j == i) {
                print("*")
            } else {
                print(" ")
            }
        }

        //Inner Loop For Spaces - First Half
        for (j in 1..(2 * (n - i))) {
            //cell (i, j)
            print(" ")
        }

        //Inner Loop For Ending Stars
        for (j in 1..i) {
            //cell (i, j)
            if (j == 1 || j == i) {
                print("*")
            } else {
                print(" ")
            }
        }
        println()
    }
}

/**
 *  * 2.Print a hollow Rhombus.
 *  *          *****
 *  *         *   *
 *  *        *   *
 *  *       *   *
 *  *      *****
 */
private fun printAHollowRhombus() {
    val n = 5
    //Outer Loop
    for (i in 1..n) {

        //Loop for spaces
        for (j in 1..n - i) {
            print(" ")
        }

        //Loop for stars
        for (j in 1..n) {
            if (i == 1 || i == n) {
                print("*")
            } else {
                if (j == 1 || j == n) {
                    print("*")
                } else {
                    print(" ")
                }
            }
        }
        println()
    }
}

/**
 *  * 3.Print Pascal’s Triangle.
 *  *          1
 *  *         1 1
 *  *        1 2 1
 *  *       1 3 3 1
 *  *      1 4 6 4 1
 */
private fun printPascalsTriangle() {
    val n = 5

    //TODO fix this
    //Outer Loop
    for (i in 1..n) {

        //Loop for spaces
        for (k in 1..n-i) {
            print(" ")
        }

        //Loop for numbers
        for (j in 1..i) {
            if (j == 1 || j == i) {
                print("1 ")
            } else {
                if (j == i - 1) {
                    print("${j - 1} ")
                } else {
                    print("${j + 1} ")
                }
            }
        }
        println()
    }
}

/**
 *  * 4.Print half Pyramid.
 *  *          1
 *  *         1 2
 *  *        1 2 3
 *  *       1 2 3 4
 *  *      1 2 3 4 5
 */
private fun printHalfPyramid() {
    val n = 5
    //Outer Loop
    for (i in 1..n) {

        //Loop for spaces
        for (k in 1..n-i) {
            print(" ")
        }

        //Loop for numbers
        for (j in 1..i) {
            print("$j ")
        }
        println()
    }
}

/**
 *  * 5.Print Inverted Half Pyramid.
 *  *      1111
 *  *      222
 *  *      33
 *  *      4
 */
private fun printInvertedHalfPyramid() {
    val n = 4
    //Outer Loop
    for (i in n downTo 1) {
        //Loop for numbers
        for (j in 1..i) {
            print(n + 1 - i)
        }
        println()
    }
}


fun main() {
    printPascalsTriangle()
}