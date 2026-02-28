package com.learn.kotlin.lecture_21_backtracking_sudoku_solver

/**
 * Sudoku:- Is a game which has a matrix of rows and columns
 * and in each block of matrix we have some numbers added and some places are empty
 * on those empty places we have to add a number which will be good place for that number.
 * Rule1:- If a number is added in a row so that number will not be repeated in same row
 * Rule2:- If a number is added in a column so that number will not be repeated in same colum
 * Rule3:- If a number is added in small part of 3X3 matric it should not be repeated in that grid.
 * (1 to 9) once in a ROW, COLUMN and GRID(3X3)
 *
 * Write a program to solve a Sudoku puzzle by filling the empty cells.
 * A sudoku solution must satisfy all of the following rules:
 * Each of the digits 1-9 must occur exactly once in each row.
 * Each of the digits 1-9 must occur exactly once in each column.
 * Each of the digits 1-9 must occur exactly once in each of the 9 3x3 sub-boxes of the grid.
 * The '.' character indicates empty cells.
 *board = [
 *          ["5","3",".",".","7",".",".",".","."],
 *          ["6",".",".","1","9","5",".",".","."],
 *          [".","9","8",".",".",".",".","6","."],
 *          ["8",".",".",".","6",".",".",".","3"],
 *          ["4",".",".","8",".","3",".",".","1"],
 *          ["7",".",".",".","2",".",".",".","6"],
 *          [".","6",".",".",".",".","2","8","."],
 *          [".",".",".","4","1","9",".",".","5"],
 *          [".",".",".",".","8",".",".","7","9"]
 *        ]
 * output = [
 *            ["5","3","4","6","7","8","9","1","2"],
 *            ["6","7","2","1","9","5","3","4","8"],
 *            ["1","9","8","3","4","2","5","6","7"],
 *            ["8","5","9","7","6","1","4","2","3"],
 *            ["4","2","6","8","5","3","7","9","1"],
 *            ["7","1","3","9","2","4","8","5","6"],
 *            ["9","6","1","5","3","7","2","8","4"],
 *            ["2","8","7","4","1","9","6","3","5"],
 *            ["3","4","5","2","8","6","1","7","9"]
 *          ]
 *  Code:-
 *      StartingRow = 3*(row/3) & StartingCol = 3*(col/3)
 *      StartingRow = row - row%3 & StartingCol = col - col%3
 *
 */
fun isSafe(board: Array<CharArray>, row: Int, col: Int, number: Int): Boolean {
    //column
    for (i in board.indices) {
        if (board[i][col] == (number + '0'.code).toChar()) {
            return false
        }
    }


    //row
    for (j in board.indices) {
        if (board[row][j] == (number + '0'.code).toChar()) {
            return false
        }
    }


    //grid
    val sr = 3 * (row / 3)
    val sc = 3 * (col / 3)

    for (i in sr..<sr + 3) {
        for (j in sc..<sc + 3) {
            if (board[i][j] == (number + '0'.code).toChar()) {
                return false
            }
        }
    }

    return true
}

fun helper(board: Array<CharArray>, row: Int, col: Int): Boolean {
    if (row == board.size) {
        for (i in board.indices) {
            for (j in board[i].indices) {
                print("${board[i][j]}, ")
            }
            println()
        }
        return true
    }

    var nrow = 0
    var ncol = 0

    if (col == board.size - 1) {
        nrow = row + 1
        ncol = 0
    } else {
        nrow = row
        ncol = col + 1
    }

    if (board[row][col] != '.') {
        if (helper(board, nrow, ncol)) {
            return true
        }
    } else {
        //fill the place

        for (i in 1..9) {
            if (isSafe(board, row, col, i)) {
                board[row][col] = (i + '0'.code).toChar()
                if (helper(board, nrow, ncol)) return true
                else board[row][col] = '.'
            }
        }
    }

    return false
}

fun solveSudoku(board: Array<CharArray>) {
    helper(board, 0, 0)
}

fun main() {
    val board: Array<CharArray> = arrayOf(
        charArrayOf('5', '3', '.', '.', '7', '.', '.', '.', '.'),
        charArrayOf('6', '.', '.', '1', '9', '5', '.', '.', '.'),
        charArrayOf('.', '9', '8', '.', '.', '.', '.', '6', '.'),
        charArrayOf('8', '.', '.', '.', '6', '.', '.', '.', '3'),
        charArrayOf('4', '.', '.', '8', '.', '3', '.', '.', '1'),
        charArrayOf('7', '.', '.', '.', '2', '.', '.', '.', '6'),
        charArrayOf('.', '6', '.', '.', '.', '.', '2', '8', '.'),
        charArrayOf('.', '.', '.', '4', '1', '9', '.', '.', '5'),
        charArrayOf('.', '.', '.', '.', '8', '.', '.', '7', '9')
    )
    solveSudoku(board)
}