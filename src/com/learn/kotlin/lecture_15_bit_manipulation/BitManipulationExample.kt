package com.learn.kotlin.lecture_15_bit_manipulation

import java.util.Scanner

/**
 * Bit Manipulation in Java
 * 1. Get Bit
 *    int n = 5; //0101
 *    int pos = 3;
 *    int bitMask = 1<<pos;
 *
 *
 *    if((bitMask & n) == 0) {
 *        System.out.println("bit was zero");
 *    } else {
 *        System.out.println("bit was one");
 *    }
 *
 * 2. Set Bit
 *     int n = 5; //0101
 *     int pos = 1;
 *     int bitMask = 1<<pos;
 *
 *
 *     int newNumber = bitMask | n;
 *     System.out.println(newNumber);
 *
 * 3. Clear Bit
 *    int n = 5; //0101
 *    int pos = 2;
 *    int bitMask = 1<<pos;
 *    int newBitMask = ~(bitMask);
 *    int newNumber = newBitMask & n;
 *    System.out.println(newNumber);
 *
 * 4. Update Bit
 *     Scanner sc = new Scanner(System.in);
 *     int oper = sc.nextInt();
 *     // oper=1 -> set; oper=0 -> clear
 *     int n = 5;
 *     int pos = 1;
 *
 *     int bitMask = 1<<pos;
 *     if(oper == 1) {
 *         //set
 *         int newNumber = bitMask | n;
 *         System.out.println(newNumber);
 *     } else {
 *        //clear
 *        int newBitMask = ~(bitMask);
 *        int newNumber = newBitMask & n;
 *        System.out.println(newNumber);
 *     }
 *
 */

//1. Get Bit
fun bitManipulationGetBitExample() {
    val n = 5 //0101
    val position = 3
    val bitMask = 1 shl position

    if ((bitMask and n) == 0) {
        println("bit was zero")
    } else {
        println("bit was one")
    }
}

//2. Set Bit
fun bitManipulationSetBitExample() {
    val n = 5 //0101
    val pos = 1
    val bitMask = 1 shl pos

    val newNumber = bitMask or n
    println(newNumber)
}

//3. Clear Bit
fun bitManipulationClearBitExample() {
    val n = 5 //0101
    val pos = 2
    val bitMask = 1 shl pos
    val newBitMask = (bitMask).inv()
    val newNumber = newBitMask and n
    println(newNumber)
}

//4. Update Bit
fun bitManipulationUpdateBitExample() {
    val sc: Scanner = Scanner(System.`in`)
    val oper: Int = sc.nextInt()

    // oper=1 -> set; oper=0 -> clear
    val n = 5
    val pos = 1

    val bitMask = 1 shl pos
    if (oper == 1) {
        //set
        val newNumber = bitMask or n
        println(newNumber)
    } else {
        //clear
        val newBitMask = (bitMask).inv()
        val newNumber = newBitMask and n
        println(newNumber)
    }
}

/**
 * Homework Questions
 * Write a program to find if a number is a power of 2 or not.
 * Write a program to toggle a bit a position = “pos” in a number “n”.
 * Write a program to count the number of 1’s in a binary representation of the number.
 * Write 2 functions => decimalToBinary() & binaryToDecimal() to convert a number from one number system to another. [BONUS]
 */

fun main() {
    bitManipulationSetBitExample()
}