package com.learn.kotlin.lecture_19_recursion_3

/**
 * Question1 - Print all permutations of string "abc"
 * Permutations:- All possible combinations of a letter
 * "abc" -> "abc", "acb", "bac", "bca", "cab", "cba"
 * So there is 3 characters and wwe can arrange it in 3 ways
 * 3P3 = 3! => 3X2X1 = 6
 * Time Complexity = O(n!)
 */
private fun printPermutations(input: String, permutation: String) {
    if (input.length == 0) {
        println(permutation)
        return
    }

    for (index in input.indices) {
        val currentChar = input[index]
        //"abc" -> "ab"
        val newString = input.substring(0, index) + input.substring(index + 1)
        printPermutations(input = newString, permutation = permutation.plus(currentChar))
    }
}

/**
 * Question2 - Count total paths in a maze to move from (0, 0) to (n, m)
 * n = 3, m = 3 constraint is you can move in right and down directions only
 * Example:-
 *     val n = 3; val m = 3
 *     val result = calculatePathCount(row = 0, column = 0, n = n, m = m)
 *     println(result)
 */
private fun calculatePathCount(row: Int, column: Int, n: Int, m: Int): Int {
    if (row == n || column == m) {
        return 0
    }
    if (row == n - 1 && column == m - 1) {
        return 1
    }
    //move downwards
    val downPaths = calculatePathCount(row = row + 1, column = column, n = n, m = m)

    //move right
    val rightPaths = calculatePathCount(row = row, column = column + 1, n = n, m = m)

    return downPaths + rightPaths
}

/**
 * Question3 - Place Tiles of size (1 X m) in a floor of size (n X m)
 * n = 4, m = 2
 * Example:-
 *     val n = 4; val m = 2
 *     val result = placeTiles(n = n, m = m)
 *     println(result)
 */
private fun placeTiles(n: Int, m: Int): Int {
    if (n == m) {
        return 2
    }
    if (n < m) {
        return 1
    }
    //vertically
    val verticalPlacements = placeTiles(n = n - m, m = m)

    //move right
    val horizontalPlacements = placeTiles(n = n - 1, m = m)

    return verticalPlacements + horizontalPlacements
}

/**
 * Question4 - Find the number of ways in which you can invite n people to
 * your party, single or in pairs
 * n = 4
 * Example:-
 *     val n = 4
 *     val result = callGuests(n = n)
 *     println(result)
 */
private fun callGuests(n: Int): Int {
    if (n <= 1) {
        return 1
    }
    //single
    val ways1 = callGuests(n = n - 1)

    //pair
    val ways2 = (n - 1) * callGuests(n = n - 2)

    return ways1 + ways2
}

/**
 * Question5 - Print all the subsets of a set of first n natural numbers
 * n = 3
 * Example:-
 *     val n = 4
 *     val result = callGuests(n = n)
 *     println(result)
 */
private fun printSubsets(subsets: MutableList<Int>) {
    for (i in 0 until subsets.size) {
        print("${subsets[i]} ")
    }
    println()
}
private fun findSubsets(n: Int, subsets: MutableList<Int>) {
    if (n == 0) {
        printSubsets(subsets)
        return
    }

    //add hoga
    subsets.add(n)
    findSubsets(n = n - 1, subsets = subsets)

    //add nahi hoga
    subsets.remove(subsets.size - 1)
    findSubsets(n = n - 1, subsets = subsets)
}

fun main() {
    val n = 3
    val subsets = mutableListOf<Int>()
    findSubsets(n = n, subsets = subsets)
}