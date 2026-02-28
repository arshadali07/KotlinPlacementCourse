package com.learn.kotlin.lecture_12_strings

import java.util.Scanner

/**
 * String declarations
 * For Java
 *   String name = "Tony;
 *   String fullName = "Tony Stark;
 *   String fullName = "Tony Stark;
 * For Kotlin
 *   val name = "Tony"
 *   val fullName = "Tony Stark
 *   val fullName = "Tony Stark
 * In Kotlin we don't define type based on literal value it can inference its type
 */

/**
 * 1. Take String input from user
 */
private fun takeStringInputFromUser() {
    val scanner = Scanner(System.`in`)
//    val name = scanner.next() // For taking a single word before space
    val name = scanner.nextLine() // For taking a sentence
    println("Your name is $name")
}

/**
 * 2. String Concatenation
 * Adding two strings into one
 */
private fun stringConcatenation() {
    val firstName = "Tony"
    val lastName = "Stark"
    val fullName = firstName + "@" + lastName
    println(fullName)
}

/**
 * Different various functions for Strings
 * 1. Concatenation (Joining 2 strings)
 *      String firstName = "Tony";
 *      String secondName = "Stark";
 *      String fullName = firstName + " " + secondName;
 *      System.out.println(fullName);
 *
 * 2. String length
 *      String firstName = "Tony";
 *      String secondName = "Stark";
 *      String fullName = firstName + " " + secondName;
 *      System.out.println(fullName.length());
 *
 * 3. Access characters of a string
 *      String firstName = "Tony";
 *      String secondName = "Stark";
 *      String fullName = firstName + " " + secondName;
 *      for(int i=0; i<fullName.length(); i++) {
 *          System.out.println(fullName.charAt(i));
 *      }
 *
 * 4. Compare 2 strings
 *      String name1 = "Tony";
 *      String name2 = "Tony";
 *
 *      if(name1.equals(name2)) {
 *          System.out.println("They are the same string");
 *      } else {
 *          System.out.println("They are different strings");
 *      }
 *
 *      //DO NOT USE == to check for string equality
 *      //Gives correct answer here
 *      if(name1 == name2) {
 *          System.out.println("They are the same string");
 *      } else {
 *          System.out.println("They are different strings");
 *      }
 *
 *      //Gives incorrect answer here
 *      if(new String("Tony") == new String("Tony")) {
 *          System.out.println("They are the same string");
 *      } else {
 *          System.out.println("They are different strings");
 *      }
 *
 *      //int compareTo() method overview
 *      //1. if s1 > s2 then +ve value
 *      //2. if s1 == s2 then 0 value
 *      //3. if s1 < s2 then -ve value
 *
 *      Eg: "hello" == "hello"
 *      Eg: "hello" > "cello"
 *      Eg: "hello" < "wello"
 *      Eg: "aahello" > "aabello"
 *
 *      if(name1.compareTo(name2) == 0) {
 *           System.out.println("Strings are equal");
 *      } else if (name1.compareTo(name2) > 0) {
 *           System.out.println("Name 1 string greater");
 *      } else {
 *           System.out.println("Name 2 string lesser");
 *      }
 * 5. Substring : The substring of a string is a subpart of it.
 *      String sentence = "My name is Tony";
 *      //substring(begIndex, endIndex);
 *      String name = sentence.substring(11, sentence.length());
 *      //Output => "Tony"
 *      String name = "TonyStark";
 *      System.out.println(name.substring(0, 4));
 *      //Output => "Tony"
 * 6. ParseInt Method of Integer class
 *       String str = "123";
 *       int number = Integer.parseInt(str);
 *       System.out.println(number);
 * 7. ToString Method of String class
 *       int number = 123;
 *       String str = Integer.toString(number);
 *       System.out.println(str.length());
 * 8. ALWAYS REMEMBER : Java Strings are Immutable.
 */


/**
 * Question 1. Take an array of Strings input from the user
 * & find the cumulative (combined) length of all those strings.
 */
private fun findCombinedLengthOfStringArray() {
    val scanner = Scanner(System.`in`)
    print("Enter size of the string array : ")
    val size = scanner.nextInt()
    val strings = Array(size) { "" }

    var totalLength = 0
    for (i in strings.indices) {
        print("Enter ${i + 1} string : ")
        val string = scanner.next()
        strings[i] = string
        totalLength += string.length
    }
    println("Total length is $totalLength")
}

/**
 * Input a string from the user.
 * Create a new string called ‘result’ in which you will
 * replace the letter ‘e’ in the original string with letter ‘i’.
 * Example :
 * original = “eabcdef’ ; result = “iabcdif”
 * Original = “xyz” ; result = “xyz”
 */
private fun takeInputStringReplaceEWithI() {
    val scanner = Scanner(System.`in`)
    print("Enter your string : ")
    val inputString = scanner.next()

    var result = ""
    for (i in inputString.indices) {
        result += if (inputString[i] == 'e') {
            'i'
        } else {
            inputString[i]
        }
    }
    println("Replaced E with I string is $result")
}

/**
 * Input an email from the user. You have to create a username from the email by deleting the part that comes after ‘@’. Display that username to the user.
 * Example :
 * email = “apnaCollegeJava@gmail.com” ; username = “apnaCollegeJava”
 * email = “helloWorld123@gmail.com”; username = “helloWorld123”
 */
private fun takeInputOfEmailAndCreateUserName() {
    val scanner = Scanner(System.`in`)
    print("Enter your email : ")
    val email = scanner.next()

    var userName = ""
    for (i in email.indices) {
        if (email[i] == '@') {
            break
        } else {
            userName += email[i]
        }
    }
    println("Your user name is : $userName")
}

fun main() {
    takeInputOfEmailAndCreateUserName()
}