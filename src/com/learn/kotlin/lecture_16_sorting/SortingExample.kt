package com.learn.kotlin.lecture_16_sorting

/**
 * In DSA (Data Structures & Algorithms), sorting is the process of arranging data in a particular order — usually ascending or descending.
 * There are two categories of sorting algorithms:
 * 🧮 Comparison-based Sorting: Bubble, Selection, Insertion, Merge, Quick, Heap
 *
 * ⚡ Non-comparison-based Sorting: Counting, Radix, Bucket (used mostly for integers)
 *
 * Below is a clear and practical explanation of each sorting technique, with Kotlin code examples
 */

private fun <T> printArray(array: Array<T>) {
    for (element in array) {
        print("$element, ")
    }
}

/**
 * Bubble Sort
 * Idea: if arr[i] > arr[i+1] swap them. To place the element in their respective position,
 * we have to do the following operation N-1 times.
 * Time Complexity: O(N²)
 */

/**
 * 🫧 1. Bubble Sort
 *
 * Concept:
 * Repeatedly compare adjacent elements and swap them if they’re in the wrong order.
 * Largest element “bubbles up” to the end in each pass.
 *
 * Time Complexity:
 * Worst & Average: O(n²)
 * Best: O(n) (when already sorted)
 *
 * Kotlin Example:
 * fun bubbleSort(arr: IntArray) {
 *     val n = arr.size
 *     for (i in 0 until n - 1) {
 *         for (j in 0 until n - i - 1) {
 *             if (arr[j] > arr[j + 1]) {
 *                 val temp = arr[j]
 *                 arr[j] = arr[j + 1]
 *                 arr[j + 1] = temp
 *             }
 *         }
 *     }
 * }
 *
 *  * fun bubbleSort(arr: IntArray) {
 *        //2, 1, 7, 8, 2
 *  *     for (i in 0 until 4) {
 *  *         for (j = 1 in 0 until 4 - 1 - 1) {
 *  *             if (arr[j] > arr[j + 1]) {
 *  *                 val temp = arr[j]
 *  *                 arr[j] = arr[j + 1]
 *  *                 arr[j + 1] = temp
 *  *             }
 *  *         }
 *  *     }
 *  * }
 *
 * ✅ When to use: Simple and works well for small datasets.
 */
//Bubble Sort
fun bubbleSortAlgorithm() {
    val array = arrayOf(7, 8, 3, 1, 2)

    //bubble sort
    for (i in 0..<array.size - 1) {
        for (j in 0..<array.size - i - 1) {
            if (array[j] > array[j + 1]) {
                //swap
                val temp: Int = array[j]
                array[j] = array[j + 1]
                array[j + 1] = temp
            }
        }
    }
    printArray(array)
}

/**
 * Selection Sort
 * Idea: The inner loop selects the minimum element in
 * the unsorted array and places the elements in increasing order.
 * Time complexity: O(N²)
 */

/**
 * 🧩 2. Selection Sort
 *
 * Concept:
 * Find the smallest element in the unsorted part and place it at the beginning.
 * Repeats for the rest of the array.
 *
 * Time Complexity:
 * Always O(n²) (no matter what)
 *
 * Kotlin Example:
 * fun selectionSort(arr: IntArray) {
 *     val n = arr.size
 *     for (i in 0 until n - 1) {
 *         var minIdx = i
 *         for (j in i + 1 until n) {
 *             if (arr[j] < arr[minIdx]) minIdx = j
 *         }
 *         val temp = arr[i]
 *         arr[i] = arr[minIdx]
 *         arr[minIdx] = temp
 *     }
 * }
 *
 * ✅ When to use: Easy to implement, fewer swaps than bubble sort.
 */
//Bubble Sort
fun selectionSortAlgorithm() {
    val array = arrayOf(7, 8, 1, 3, 2)

    //selection sort
    for (i in 0..<array.size - 1) {
        var smallest = i
        for (j in i + 1..<array.size) {
            if (array[j] < array[smallest]) {
                smallest = j
            }
        }
        //swap
        val temp: Int = array[smallest]
        array[smallest] = array[i]
        array[i] = temp
    }

    printArray(array)
}

/**
 * Insertion Sort
 * Idea: Take an element from the unsorted array,
 * place it in its corresponding position in the sorted part, and shift the elements accordingly.
 * Time Complexity: O(N²)
 */

/**
 * 🪜 3. Insertion Sort
 *
 * Concept:
 * Builds the sorted array one element at a time by inserting the current element into the correct position.
 *
 * Time Complexity:
 * Worst & Average: O(n²)
 * Best: O(n) (already sorted)
 *
 * Kotlin Example:
 * fun insertionSort(arr: IntArray) {
 *     for (i in 1 until arr.size) {
 *         val key = arr[i]
 *         var j = i - 1
 *         while (j >= 0 && arr[j] > key) {
 *             arr[j + 1] = arr[j]
 *             j--
 *         }
 *         arr[j + 1] = key
 *     }
 * }
 *
 * ✅ When to use: Great for nearly sorted arrays and small datasets.
 */
//Bubble Sort
fun insertionSortAlgorithm() {
    val array = arrayOf(7, 8, 1, 3, 2)


    //insertion sort
    for (i in 1..<array.size) {
        val current: Int = array[i]
        var j = i - 1
        while (j >= 0 && array[j] > current) {
            //Keep swapping
            array[j + 1] = array[j]
            j--
        }
        array[j + 1] = current
    }


    printArray(array)
}

/**
 * 🌊 4. Merge Sort
 *
 * Concept:
 *
 * A divide and conquer algorithm.
 * Split the array into halves, sort each half recursively, and then merge them.
 *
 * Time Complexity:
 * Always O(n log n)
 *
 * Kotlin Example:
 * fun mergeSort(arr: IntArray): IntArray {
 *     if (arr.size <= 1) return arr
 *
 *     val mid = arr.size / 2
 *     val left = mergeSort(arr.sliceArray(0 until mid))
 *     val right = mergeSort(arr.sliceArray(mid until arr.size))
 *
 *     return merge(left, right)
 * }
 *
 * fun merge(left: IntArray, right: IntArray): IntArray {
 *     var i = 0
 *     var j = 0
 *     val result = mutableListOf<Int>()
 *
 *     while (i < left.size && j < right.size) {
 *         if (left[i] <= right[j]) {
 *             result.add(left[i++])
 *         } else {
 *             result.add(right[j++])
 *         }
 *     }
 *     while (i < left.size) result.add(left[i++])
 *     while (j < right.size) result.add(right[j++])
 *
 *     return result.toIntArray()
 * }
 *
 * ✅ When to use: Stable sort, good for large datasets.
 */



/**
 * ⚔️ 5. Quick Sort
 *
 * Concept:
 * Divide and conquer.
 * Pick a pivot, partition array around pivot, then recursively sort subarrays.
 *
 * Time Complexity:
 * Best & Average: O(n log n)
 * Worst: O(n²) (when pivot selection is bad)
 *
 * Kotlin Example:
 * fun quickSort(arr: IntArray, low: Int = 0, high: Int = arr.size - 1) {
 *     if (low < high) {
 *         val pi = partition(arr, low, high)
 *         quickSort(arr, low, pi - 1)
 *         quickSort(arr, pi + 1, high)
 *     }
 * }
 *
 * fun partition(arr: IntArray, low: Int, high: Int): Int {
 *     val pivot = arr[high]
 *     var i = low - 1
 *     for (j in low until high) {
 *         if (arr[j] < pivot) {
 *             i++
 *             val temp = arr[i]
 *             arr[i] = arr[j]
 *             arr[j] = temp
 *         }
 *     }
 *     val temp = arr[i + 1]
 *     arr[i + 1] = arr[high]
 *     arr[high] = temp
 *     return i + 1
 * }
 *
 * ✅ When to use: Very fast in practice for large data sets.
 */



/**
 * 🏗 6. Heap Sort
 *
 * Concept:
 * Build a max heap, then repeatedly extract the max element and rebuild the heap.
 *
 * Time Complexity:
 * Always O(n log n)
 *
 * Kotlin Example:
 * fun heapSort(arr: IntArray) {
 *     val n = arr.size
 *
 *     // Build max heap
 *     for (i in n / 2 - 1 downTo 0) heapify(arr, n, i)
 *
 *     // Extract elements from heap
 *     for (i in n - 1 downTo 0) {
 *         val temp = arr[0]
 *         arr[0] = arr[i]
 *         arr[i] = temp
 *         heapify(arr, i, 0)
 *     }
 * }
 *
 * fun heapify(arr: IntArray, n: Int, i: Int) {
 *     var largest = i
 *     val l = 2 * i + 1
 *     val r = 2 * i + 2
 *
 *     if (l < n && arr[l] > arr[largest]) largest = l
 *     if (r < n && arr[r] > arr[largest]) largest = r
 *
 *     if (largest != i) {
 *         val swap = arr[i]
 *         arr[i] = arr[largest]
 *         arr[largest] = swap
 *         heapify(arr, n, largest)
 *     }
 * }
 *
 * ✅ When to use: Good when memory usage matters (in-place O(1) extra space).
 */

fun main() {
    insertionSortAlgorithm()
}

/**
 * 📊 7. Counting Sort (Non-Comparison)
 *
 * Concept:
 * Count occurrences of each element (works only for integers or fixed range).
 * Build output array using counts.
 *
 * Time Complexity:
 * O(n + k), where k = range of input
 *
 * Kotlin Example:
 * fun countingSort(arr: IntArray): IntArray {
 *     val max = arr.maxOrNull() ?: return arr
 *     val min = arr.minOrNull() ?: return arr
 *     val range = max - min + 1
 *
 *     val count = IntArray(range)
 *     val output = IntArray(arr.size)
 *
 *     for (num in arr) count[num - min]++
 *     for (i in 1 until count.size) count[i] += count[i - 1]
 *     for (i in arr.size - 1 downTo 0) {
 *         output[count[arr[i] - min] - 1] = arr[i]
 *         count[arr[i] - min]--
 *     }
 *     return output
 * }
 *
 * ✅ When to use: When elements are integers in a small range.
 */

/**
 * 🪣 8. Bucket Sort
 *
 * Concept:
 * Distribute elements into several buckets, sort each bucket individually, then combine them.
 *
 * Time Complexity:
 * O(n + k), depends on bucket distribution.
 *
 * ✅ Commonly used for floating point numbers or uniformly distributed data.
 */

/**
 * 🧮 9. Radix Sort
 *
 * Concept:
 * Sort numbers digit by digit (starting from least significant digit).
 * Uses Counting Sort as a subroutine.
 *
 * Time Complexity:
 * O(nk), where k = number of digits.
 *
 * ✅ Good for sorting large integers efficiently.
 */

/**
 * 🆚 Summary Table
 * Algorithm	     Best	      Average	     Worst	        Stable	     Space	    Use Case
 * Bubble Sort	     O(n)	      O(n²)	         O(n²)	        ✅	         O(1)	    Easy, small data
 * Selection Sort	 O(n²)	      O(n²)	         O(n²)	        ❌	         O(1)	    Simple, few swaps
 * Insertion Sort	 O(n)	      O(n²)	         O(n²)	        ✅	         O(1)	    Nearly sorted data
 * Merge Sort	     O(n log n)	  O(n log n)	 O(n log n)	    ✅	         O(n)	    Large datasets, stable sort
 * Quick Sort	     O(n log n)	  O(n log n)	 O(n²)	        ❌	         O(log n)	Fast, practical
 * Heap Sort	     O(n log n)	  O(n log n)	 O(n log n)	    ❌	         O(1)	    In-place efficient sort
 * Counting Sort	 O(n+k)	      O(n+k)	     O(n+k)	        ✅	         O(k)	    Small integer range
 * Bucket Sort	     O(n+k)	      O(n+k)	     O(n²)	        ✅	         O(n+k)	    Uniform distribution
 * Radix Sort	     O(nk)	      O(nk)	         O(nk)	        ✅	         O(n+k)	    Large integers
 */