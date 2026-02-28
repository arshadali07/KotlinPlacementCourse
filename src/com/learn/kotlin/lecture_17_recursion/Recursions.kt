package com.learn.kotlin.lecture_17_recursion

/**
 * Question1. Print Numbers from 5 to 1 using recursion
 */
private fun printDecreasingNumbersUsingRecursion(input: Int) {
    return if (input < 1) return
    else {
        println(input)
        printDecreasingNumbersUsingRecursion(input - 1)
    }
}

/**
 * Question2. Print Numbers from 1 to 5 using recursion
 */
private fun printIncreasingNumbersUsingRecursion(input: Int) {
    return if (input > 5) return
    else {
        println(input)
        printIncreasingNumbersUsingRecursion(input + 1)
    }
}

/**
 * Question3. Print sum of n natural numbers decreasing order
 */
private fun sumOfNDecreasingNaturalNumberUsingRecursion(input: Int): Int {
    return if (input < 1) 0
    else {
        input + sumOfNDecreasingNaturalNumberUsingRecursion(input - 1)
    }
}

/**
 * Question4. Print sum of n natural numbers increasing order
 */
private fun sumOfNIncreasingNaturalNumberUsingRecursion(input: Int): Int {
    return if (input > 5) 0
    else {
        input + sumOfNIncreasingNaturalNumberUsingRecursion(input + 1)
    }
}

/**
 * Question5. Print sum of n natural numbers increasing order Apna College
 */
private fun sumOfNIncreasingNaturalNumberUsingRecursionApnaCollege(i: Int, sum: Int) {
    if (i > 5) {
        println(sum)
        return
    }
    val newSum = sum + i
    sumOfNIncreasingNaturalNumberUsingRecursionApnaCollege(i = i + 1, sum = newSum)
}

/**
 * Question5. Print factorial of a number n
 */
private fun printFactorialOfN(n: Int, factorial: Int) {
    if (n < 1) {
        println(factorial)
        return
    }
    val factorial = factorial * n
    printFactorialOfN(n = n - 1, factorial = factorial)
}

/**
 * Question6. Calculate factorial of a number n
 */
private fun calculateFactorial(number: Int): Int {
    if (number <= 1) return 1
    return number * calculateFactorial(number = number - 1)
}

/**
 * Question7. Print fibonacci sequence till nth term
 * In this Sequenc we always take initially 0, 1 and after this any number
 * which will come with sum of previous two elements
 * 0, 1, 1, 2, 3, 5, 8, 13, 21, 34 ....... n
 *
 * To get actual result print 0, 1 first and pass term - 2 as we already have printed 2 elements
 * Use this code to print
 *     val first = 0
 *     val second = 1
 *     val term = 7
 *     print("$first, $second, ")
 *     printFibonacciSequence(first = first, second = second, term = term - 2)
 */
private fun printFibonacciSequence(first: Int, second: Int, term: Int) {
    if (term <= 0) return
    val fibonacci = first + second
    print("$fibonacci, ")
    printFibonacciSequence(first = second, second = fibonacci, term = term - 1)
}

/**
 * Question8. Calculate x^n (Stack height = n)
 */
private fun calculatePower(x: Int, n: Int): Int {
    if (x <= 0) return 0
    if (n <= 0) return 1
    return x * calculatePower(x = x, n = n - 1)
}

/**
 * Question9. Print x^n (Stack height = n)
 */
private fun printCalculatedPower(x: Int, n: Int, result: Int) {
    //TODO Fix this function
    if (x <= 0 || n <= 0) {
        println(result)
        return
    }
    val subtractedPower = n - 1
    val power = x * subtractedPower
    printCalculatedPower(x = x, n = subtractedPower, result = power)
}

/**
 * Question10. Calculate x^n (Stack height = LogN)
 *                   x^n
 *               /        \
 *            x^n/2   *   x^n/2
 *          /    \       /     \
 *       x^n/4 * x^n/4  x^n/4 * x^n/4
 *
 * For Even
 *                   x^4
 *               /        \
 *            x^2   *     x^2
 *          /    \       /     \
 *       x^1  *  x^1    x^1 * x^1
 *
 * For Odd
 *                  x^5
 *               /        \
 *            x^2   *     x^2 * x //here we are multiplying extra x to get actual power
 *          /    \       /   \
 *       x^1  *  x^1    x^1 * x^1
 */
private fun calculatePowerStackLogN(x: Int, n: Int): Int {
    if (x <= 0) return 0
    if (n <= 0) return 1
    return if (n % 2 == 0) { //If Even
        calculatePower(x = x, n = n / 2) * calculatePower(x = x, n = n / 2)
    } else { //If Odd
        calculatePower(x = x, n = n / 2) * calculatePower(x = x, n = n / 2) * x
    }
}


fun main() {
    println(calculatePowerStackLogN(x = 2, n = 5))
}