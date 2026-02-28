package com.learn.kotlin.lecture_14_operators_and_binary_number_system

/**
 * Operators: Symbols that tell compiler to perform some operations
 * 1. Arithmetic Operators
 *    A. Binary Arithmetic Operators: To perform operation there should be two operands
 *       A = 10, B = 5
 *        + (Add)       => A + B = 15
 *        - (Subtract)  => A - B = 5
 *        * (Multiply)  => A * B = 50
 *        / (Divide)    => A / B = 2
 *        % (Modulo)    => A % B = 0 (Remainder)
 *    B. Unary Arithmetic Operators: To perform operation only one operand needed
 *       ++ (Increment)
 *          Pre-Increment (++a) => First change value then use
 *              int a = 10;
 *              int b = 0;
 *
 *              b = ++a;
 *              System.out.println(a); //11
 *              System.out.println(b); //11
 *
 *          Post-Increment (a++) => First use then change value
 *              int a = 10;
 *              int b = 0;
 *
 *              b = a++;
 *              System.out.println(a); //11
 *              System.out.println(b); //10
 *
 *       -- (Decrement) => A-- = 9
 *          Pre-Decrement (--a) => First change value then use
 *              int a = 10;
 *              int b = 0;
 *
 *              b = --a;
 *              System.out.println(a); //9
 *              System.out.println(b); //9
 *
 *          Post-Decrement (a--) => First use then change value
 *              int a = 10;
 *              int b = 0;
 *
 *              b = a--;
 *              System.out.println(a); //9
 *              System.out.println(b); //10
 *
 * 2. Relational Operators: Tell relation between two operands
 *       A = 10, B = 5
 *        == (equal to)               => A == B = false
 *        != (not equal to)           => A != B = true
 *        >  (greater than)           => A > B = true
 *        <  (less than)              => A < B = false
 *        >= (greater than equal to)  => A >= B = true
 *        <= (less than equal to)     => A <= B = false
 *
 * 3. Logical Operators: To check if statement is logically correct or wrong
 *       A = 10, B = 5
 *        && (Logical AND)               => (A == B && A != B) = false
 *        || (Logical OR)                => (A == B || A != B) = true
 *        !  (Logical NOT)               => !(A == B || A != B) = false
 *
 * 4. Bitwise Operators: Perform operations on Binary Numbers
 *       A = 0101, B = 0110
 *        & (Binary AND)              => A & B = 0100
 *        | (Binary OR)               => A | B = 0111
 *        ^ (Binary XOR)              => A ^ B = 0011
 *        ~ (Binary One's Complement) => ~A    = 1010
 *        << (Binary Left Shift)      => A<<1  = 1010
 *        >> (Binary Right Shift)     => A>>1  = 0010
 *
 * 5. Assignment Operators: Operate and assign value same time
 *       A = 10, B = 5
 *        =  (Assign)              => A  = B  (Assigns B value into A)
 *        += (Add and Assign)      => A += B (Add B value into A and Assigns into A)
 *        -= (Subtract and Assign) => A -= B (Subtract B value into A and Assigns into A)
 *        *= (Multiply and Assign) => A *= B (Multiply B value into A and Assigns into A)
 *        /= (Divide and Assign)   => A /= B (Divide B value into A and Assigns into A)
 */

fun main() {

}