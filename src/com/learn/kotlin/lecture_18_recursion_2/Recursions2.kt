package com.learn.kotlin.lecture_18_recursion_2

import java.util.Stack

/**
 * Question1 - Tower of Hanoi
 *    There is platform and on top that we have three pillars Source, Helper and Destination
 *    At source pillar we have n disks staked from n to 1 in bottom to top.(1 is smallest and n is largest)
 *    we have to transfer these disks in same order to Destination Pillar.
 * Rules:-
 *      1. Only one disk transferred in 1 step
 *      2. Smaller disks are always kept on larger disks
 *
 *      val n = 2
 *     towerOfHanoi(n = n, source = "S", helper = "H", destination = "D")
 */
private fun towerOfHanoi(n: Int, source: String, helper: String, destination: String) {
    if (n <= 1) {
        println("Transferring disk $n from $source to $destination")
        return
    }
    towerOfHanoi(n = n - 1, source = source, helper = destination, destination = helper)
    println("Transferring disk $n from $source to $destination")
    towerOfHanoi(n = n - 1, source = helper, helper = source, destination = destination)
}

/**
 * Question2 - Print a string in reverse
 * "abcd" to "dcba"
 */
private fun printAStringInReverse(input: String, index: Int) {
    if (index == 0) {
        print(input[index])
        return
    }
    print(input[index])
    printAStringInReverse(input = input, index = index - 1)
}

/**
 * Question3 - Find the first and last occurrence of an element in string
 * "abaacdaefaah" here we have to check first and last occurrence of a
 * first = 0 and last = 10
 */
private var first = -1
private var last = -1
private fun findOccurrenceOfFirstAndLastOfString(input: String, index: Int, element: Char) {
    if (index == input.length) {
        print("Occurrence First = $first and Last = $last")
        return
    }
    val currentChar = input[index]
    if (currentChar == element) {
        if (first == -1) {
            first = index
        } else {
            last = index
        }
    }
    findOccurrenceOfFirstAndLastOfString(input = input, index = index + 1, element = element)
}

/**
 * Question4 - Check if na array is sorted (Strictly Increasing)
 * [1, 2, 3, 4, 5] true
 * [1, 2, 3, 4, 4] false (It is sorted but not Strictly Increasing)
 * [5, 4, 3, 2, 1] false
 */
private fun isArraySorted(array: IntArray, index: Int): Boolean {
    if (index == array.size - 1) {
        return true
    }
    //First way
//    return if (array[index] < array[index + 1]) {
//        //Array is sorted till now
//        isArraySorted(array = array, index = index + 1)
//    } else {
//        false
//    }
    //Second way
    return if (array[index] >= array[index + 1]) {
        //Array is unsorted
        false
    } else {
        isArraySorted(array = array, index = index + 1)
    }
}

/**
 * Question5 - Move all "x" to end of the string
 * "axbcxxd" -> "abcdxxx"
 */
private fun moveAllXToEnd(input: String, index: Int, count: Int, output: String) {
    if (index == input.length) {
        var newOutput = output
        repeat(count) {
            newOutput += 'x'
        }
        println(newOutput)
        return
    }

    val current = input[index]
    if (current == 'x') {
        moveAllXToEnd(input = input, index = index + 1, count = count + 1, output = output)
    } else {
        moveAllXToEnd(input = input, index = index + 1, count = count, output = output.plus(current))
    }
}

/**
 * Question6 - Remove duplicates in a string
 * "abbccda" -> "abcd"
 */
private val charContainMap = BooleanArray(26)
private fun removeDuplicates(input: String, index: Int, output: String) {
    if (index == input.length) {
        println(output)
        return
    }

    val current = input[index]
    if (charContainMap[current - 'a']) {
        removeDuplicates(input = input, index = index + 1, output = output)
    } else {
        charContainMap[current - 'a'] = true
        removeDuplicates(input = input, index = index + 1, output = output.plus(current))
    }
}

/**
 * Important question
 * Question7 - Print all subsequences of a string
 * "abc" take example
 * Subsequences -> "abc", "ab", "bc", "ac", "a", "b", "c", ""
 * Subsequences are combination of given characters where order and repetition remains same
 */
private fun subsequencesFromString(input: String, index: Int, output: String) {
    if (index == input.length) {
        println(output)
        return
    }

    val current = input[index]
    //Current char want to be added
    subsequencesFromString(input = input, index = index + 1, output = output.plus(current))

    //Current char don't want to be added
    subsequencesFromString(input = input, index = index + 1, output = output)
}

/**
 * Important question
 * Question8 - Print all the unique subsequences of a string
 * "aaa" take example
 * Subsequences -> "aaa", "aa", "a", ""
 * Subsequences are combination of given characters where order and repetition remains same
 *
 *     val input = "aaa"
 *     val set = mutableSetOf<String>()
 *     uniqueSubsequencesFromString(input = input, index = 0, output = "", set = set)
 */
private fun uniqueSubsequencesFromString(input: String, index: Int, output: String, set: MutableSet<String>) {
    if (index == input.length) {
        if (set.contains(output)) {
            return
        } else {
            println(output)
            set.add(output)
            return
        }
    }

    val current = input[index]
    //Current char want to be added
    uniqueSubsequencesFromString(input = input, index = index + 1, output = output.plus(current), set = set)

    //Current char don't want to be added
    uniqueSubsequencesFromString(input = input, index = index + 1, output = output, set = set)
}

/**
 * Important question
 * Question9 - Print featured phones keypad combinations
 *    0 -> .
 *    1 -> abc
 *    2 -> def
 *    3 -> ghi
 *    4 -> jkl
 *    5 -> mno
 *    6 -> pqrs
 *    7 -> tu
 *    8 -> vwx
 *    9 -> yz
 * Here we have to print all the combinations of entered key by user
 * example: "23" -> "dg", "dh", "di", "eg", "eh", "ei", "fg", "fh", "fi"
 */
private val keypadMap = arrayOf(".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz")
private fun printKeypadCombinations(input: String, index: Int, combination: String) {
    if (index == input.length) {
        println(combination)
        return
    }

    val current = input[index]
    val mapping = keypadMap[current - '0']
    for (i in mapping.indices) {
        printKeypadCombinations(input = input, index = index + 1, combination = combination.plus(mapping[i]))
    }
}

fun main() {
    val result = findMedianSortedArrays(nums1 = intArrayOf(1, 3), nums2 = intArrayOf(2))
    println(result)
}

fun lengthOfLongestSubstringSet(input: String): Int {
    val array = arrayOf<Int>()
    val array2 = arrayOf<Int>()
    val result = array + array2
    val set = mutableSetOf<Char>() //_,_,_,b
    var maxLength = 0 //1,2,3
    var start = 0 //1,2,3,4
    var end = 0 //1,2,3,4

    while (end < input.length) {
        //a,b,c,a,b,c,b,b
        if (!set.contains(input[end])) {
            set.add(input[end])
            maxLength = maxOf(maxLength, end - start + 1)
            end++
        } else {
            set.remove(input[start])
            start++
        }
    }
    return maxLength
}

fun findMedianSortedArrays(nums1: IntArray, nums2: IntArray): Double {
    val newArray = nums1 + nums2
    newArray.sort()
    println(newArray.toList())
    val size = newArray.size
    val dividend = size / 2
    return if (size % 2 == 0) { //Even
        val result = newArray[dividend - 1] + newArray[dividend]
        println("If block -----> $result")
        result.toDouble() / 2.0
    } else { //Odd
        val result = newArray[dividend]
        println("Else block -----> $result")
        result.toDouble() / 2.0
    }
}