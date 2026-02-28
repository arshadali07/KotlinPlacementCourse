package com.learn.kotlin.lecture_22_merge_sort

/**
 * MergeSort:- Is a sorting algorithm used to sort unsorted arrays in sorted arrays
 * Example:
 *     Unsorted Array = [6, 3, 9, 5, 2, 8]
 *     Sorted Array   = [2, 3, 5, 6, 8, 9]
 * This sorting algorithm is based on Divide & Conquer problem
 * MergeSort Algorithm Time Complexity is - O(nlogn)
 *
 */
//Conquer takes O(n)
private fun conquer(array: IntArray, startIndex: Int, mid: Int, endIndex: Int) {
    val merged = IntArray(size = endIndex - startIndex + 1)

    var index1 = startIndex
    var index2 = mid + 1
    var x = 0

    while (index1 <= mid && index2 <= endIndex) {
        if (array[index1] <= array[index2]) {
            merged[x++] = array[index1++]
        } else {
            merged[x++] = array[index2++]
        }
    }

    while (index1 <= mid) {
        merged[x++] = array[index1++]
    }

    while (index2 <= endIndex) {
        merged[x++] = array[index2++]
    }

    var i = 0
    var j = startIndex

    while (i < merged.size) {
        // your logic here
        array[j] = merged[i]
        i++
        j++
    }
}

//Divide takes O(logn)
private fun divide(array: IntArray, startIndex: Int, endIndex: Int) {
    if (startIndex >= endIndex) {
        return
    }

    val mid = startIndex + (endIndex - startIndex) / 2
    divide(array = array, startIndex = startIndex, endIndex = mid)
    divide(array = array, startIndex = mid + 1, endIndex = endIndex)
    conquer(array = array, startIndex = startIndex, mid = mid, endIndex = endIndex)
}

fun main() {
    val array = intArrayOf(6, 3, 9, 5, 2, 8)
    val size = array.size
    divide(array = array, startIndex = 0, endIndex = size - 1)

    for (num in array) {
        print("$num ")
    }
    println()
}