package com.learn.kotlin.lecture_20_backtracking_n_queen_problem

/**
 * Backtracking:- Find all possible solutions & use the one you want.
 * Now lets take an example to understand better
 * We have three children A, B, C and we have to arrange them in a single line
 * We call these types of problems as PERMUTATION
 * So total permutations = n! => Permutation for above = 3! => 3X2X1 => 6
 *         1          2          3
 *
 *         A          B          C  => ABC
 *         A          C          B  => ACB
 *
 *         B          A          C  => BAC
 *         B          C          A  => BCA
 *
 *         C          A          B  => CAB
 *         C          B          A  => CBA
 *
 * In this example we can say we can arrange these children in 6 ways
 * Now let's understand the above problem in Tree Visualisation
 *                 _             _                   _
 *               /               |                   \
 *             /                 |                    \
 *           /                   |                     \
 *        A _ _                B _ _                  C _ _
 *         / \                  / \                    / \
 *        /   \                /   \                 /    \
 *     A B _  A C _          B A _  B C _          C A _   C B _
 *      /       \            /        \            /        \
 *    /          \          /          \          /          \
 *   A B C     A C B      B A C      B C A     C A B        C B A
 * Time Complexity = O(n * n!)
 */
private fun printPermutations(input: String, permutation: String, index: Int) {
    if (input.isEmpty()) {
        println(permutation)
        return
    }
    for (i in input.indices) {
        val currentChar = input[i]
        val newString = input.substring(0, i) + input.substring(i + 1)
        printPermutations(input = newString, permutation = permutation.plus(currentChar), index = index + 1)
    }
}

/**
 * N-Queens
 * N X N chessboard
 * N Queens
 * Print all solutions where queens are safe
 * Time Complexity = O(n^n)
 */
fun isSafe(row: Int, col: Int, board: Array<CharArray>): Boolean {
    //horizontal
    for (j in board.indices) {
        if (board[row][j] == 'Q') {
            return false
        }
    }


    //vertical
    for (i in board.indices) {
        if (board[i][col] == 'Q') {
            return false
        }
    }


    //upper left
    var r = row
    run {
        var c = col
        while (c >= 0 && r >= 0) {
            if (board[r][c] == 'Q') {
                return false
            }
            c--
            r--
        }
    }


    //upper right
    r = row
    run {
        var c = col
        while (c < board.size && r >= 0) {
            if (board[r][c] == 'Q') {
                return false
            }
            r--
            c++
        }
    }


    //lower left
    r = row
    run {
        var c = col
        while (c >= 0 && r < board.size) {
            if (board[r][c] == 'Q') {
                return false
            }
            r++
            c--
        }
    }


    //lower right
    var c = col
    while (c < board.size && r < board.size) {
        if (board[r][c] == 'Q') {
            return false
        }
        c++
        r++
    }

    return true
}

fun saveBoard(board: Array<CharArray>, allBoards: MutableList<MutableList<String>>) {
    var row: String
    val newBoard: MutableList<String> = ArrayList()

    for (i in board.indices) {
        row = ""
        for (j in board[0].indices) {
            if (board[i][j] == 'Q') row += 'Q'
            else row += '.'
        }
        newBoard.add(row)
    }

    allBoards.add(newBoard)

    println(allBoards)
}


private fun nQueenSolver(board: Array<CharArray>, allBoards: MutableList<MutableList<String>>, col: Int) {
    if (col == board.size) {
        saveBoard(board, allBoards)
        return
    }

    for (row in board.indices) {
        if (isSafe(row, col, board)) {
            board[row][col] = 'Q'
            nQueenSolver(board, allBoards, col + 1)
            board[row][col] = '.'
        }
    }
}
private fun solveNQueens(n: Int): List<List<String>> {
    val allBoards = mutableListOf<MutableList<String>>()
    val board = Array(n) { CharArray(n) }

    nQueenSolver(board, allBoards, 0)
    return allBoards
}

fun main() {
//    val l1 = ListNode(data = 2) //2,4,3
//    l1.next = ListNode(data = 4)
//    l1.next?.next = ListNode(data = 3)
//
//    val l2 = ListNode(data = 5) //5,6,4
//    l2.next = ListNode(data = 6)
//    l2.next?.next = ListNode(data = 4)

//    val l1 = ListNode(data = 9) //9,9,9,9,9,9,9
//    l1.next = ListNode(data = 9)
//    l1.next?.next = ListNode(data = 9)
//    l1.next?.next?.next = ListNode(data = 9)
//    l1.next?.next?.next?.next = ListNode(data = 9)
//    l1.next?.next?.next?.next?.next = ListNode(data = 9)
//    l1.next?.next?.next?.next?.next?.next = ListNode(data = 9)
//    l1.next?.next?.next?.next?.next?.next?.next = ListNode(data = 9)
//    l1.next?.next?.next?.next?.next?.next?.next?.next = ListNode(data = 9)
//    l1.next?.next?.next?.next?.next?.next?.next?.next?.next = ListNode(data = 9)
//    l1.next?.next?.next?.next?.next?.next?.next?.next?.next?.next = ListNode(data = 9)
//
//    val l2 = ListNode(data = 9) //9,9,9,9
//    l2.next = ListNode(data = 9)
//    l2.next?.next = ListNode(data = 9)
//    l2.next?.next?.next = ListNode(data = 9)
//
//    addTwoNumbers(l1 = l1, l2 = l2)
}

//Input: l1 = [2,4,3], l2 = [5,6,4]
//Output: [7,0,8]
//Explanation: 342 + 465 = 807
//Input: l1 = [0], l2 = [0]
//Input: l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
data class ListNode(var data: Int) {
    var next: ListNode? = null
}

fun addTwoNumbersAllTestPassed(l1: ListNode?, l2: ListNode?): ListNode? {
    val dummyHead = ListNode(0)
    var current = dummyHead
    var p = l1
    var q = l2
    var carry = 0

    while (p != null || q != null) {
        val x = p?.data ?: 0
        val y = q?.data ?: 0
        val sum = carry + x + y
        carry = sum / 10
        current.next = ListNode(sum % 10)
        current = current.next!!

        if (p != null) p = p.next
        if (q != null) q = q.next
    }

    if (carry > 0) {
        current.next = ListNode(carry)
    }
    return dummyHead.next
}

private fun addRecursive(l1: ListNode?, l2: ListNode?, carry: Int): ListNode? {
    // Base case: if both lists are done and no carry, we're done
    if (l1 == null && l2 == null && carry == 0) {
        return null
    }

    // Get the values or 0 if the list is null
    val val1 = l1?.data ?: 0
    val val2 = l2?.data ?: 0

    // Sum the values and the carry
    val sum = val1 + val2 + carry
    val newNode = ListNode(sum % 10)
    val newCarry = sum / 10

    // Recurse with next nodes
    newNode.next = addRecursive(l1?.next, l2?.next, newCarry)

    return newNode
}







private fun addTwoNumbers(l1: ListNode?, l2: ListNode?): ListNode? {
    var iterator: ListNode? = l1
    var result = ""
    while (iterator != null) {
        result += iterator.data
        iterator = iterator.next
    }
    println(result)

    var iterator2: ListNode? = l2
    var result2 = ""
    while (iterator2 != null) {
        result2 += iterator2.data
        iterator2 = iterator2.next
    }
    println(result2)

    val calculatedValue = result.reversed().toInt() + result2.reversed().toInt()
    println(calculatedValue)
    val calculatedList = calculatedValue.toString().map { it.toString().toInt() }.reversed()

    if (calculatedList.size <= 1){
        println("Returning 0")
        return ListNode(0)
    }
    println("FirstChar = ${calculatedList.first()}, SecondChar = ${calculatedList[1]}, ThirdChar = ${calculatedList[2]}")

    //Starting from 2 value as first is already added
    var index = 1
    val originalResultNode = ListNode(data = calculatedList[0])
    var resultListNode: ListNode? = originalResultNode
    while (resultListNode != null && index < calculatedList.size) {
        println("CheckingPrevLoop ------> $resultListNode, $index")
        resultListNode.next = ListNode(data = calculatedList[index])
        resultListNode = resultListNode.next
        println("CheckingPrevLoopAfter ------> $resultListNode, $index")
        index++
    }


    var iterator3: ListNode? = originalResultNode
    var result3 = ""
    while (iterator3 != null) {
        println("LoopPrinter = ${iterator3.data}")
        result3 += iterator3.data
        iterator3 = iterator3.next
    }
    println("LastResult = $result3")
    return originalResultNode
}

