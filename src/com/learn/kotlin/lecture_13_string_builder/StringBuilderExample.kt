package com.learn.kotlin.lecture_13_string_builder

/**
 * Strings in Java are Immutable
 * Let's understand in memory when we store variables they are stored in two different places
 * 1. Stack Memory and 2. Heap Memory
 * So suppose initially we create a variable and later on we change with following
 *     String str = "h";
 *     str = str + "e";
 *     str = str + "l";
 *     str = str + "l";
 *     str = str + "o";
 * with above operation initially variable str reference will be added in Stack and an object
 * will be created in Heap with "h" and pointer will point to that object later on when we made
 * these multiple changes for change a new object will be created and older reference will be
 * removed for this frequent operation if there are numbers of variables and that changes too frequently
 * then this will create problem in Application's performance.
 *
 * To resolve this issue in Java StringBuilder is introduced for every new change there will be no
 * object creation and deletion the same object will be modified same time.
 *
 * Declaration of StringBuilder in Java
 *     StringBuilder builder = new StringBuilder("Tony");
 *     System.out.println(builder); //Tony
 *
 *     //Char at index 0
 *     System.out.println(builder.charAt(0)); //T
 *
 *     //set Char at index 0
 *     builder.setCharAt(0, 'P');
 *     System.out.println(builder); //Pony
 *
 *     //Insert Character at index 2
 *     builder.insert(2, 'o');
 *     System.out.println(builder); //Ponny
 *
 *     //Delete Character
 *     builder.delete(2, 3);
 *     System.out.println(builder); //Pony
 *
 *     //Append String
 *     builder.append(" Stark");
 *     System.out.println(builder); //Pony Stark
 *
 * Declaration of StringBuilder in Kotlin
 *     val builder = StringBuilder("Tony")
 *     println(builder) //Tony
 *
 *     //Char at index 0
 *     println(builder[0]) //T
 *
 *     //set Char at index 0
 *     builder[0] = 'P'
 *     println(builder) //Pony
 *
 *     //Insert Character at index 2
 *     builder.insert(2, 'o')
 *     println(builder) //Ponny
 *
 *     //Delete Character
 *     builder.insert(2, 3)
 *     println(builder) //Pony
 *
 *     //Append String
 *     builder.append(" Stark")
 *     println(builder) //Pony Stark
 */

/**
 * Question1: Reverse a string
 */
private fun reverseAString() {
    val builder = StringBuilder("hello")
    for (index in 0..<(builder.length / 2)) {
        val backIndex = builder.length - 1 - index

        val frontChar = builder[index]
        val backChar = builder[backIndex]

        builder[index] = backChar
        builder[backIndex] = frontChar
    }
    print(builder)
}

fun main() {
    reverseAString()
}