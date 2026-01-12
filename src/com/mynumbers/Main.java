/**
 *  Java program to use non-static methods.
 */
package com.mynumbers;

/**
 * Main class.
 */
public class Main {

    // Method to find sum of 2 numbers.
    public long summarize (long number, long number1) {

        long result = number + number1;

        return result;
    }

    // Method to find difference of 2 numbers.
    public long differentiate (long number, long number1) {

        long result = number - number1;

        return result;
    }

    // Method to find multiplication of 2 numbers.
    public long multiply (long number, long number1) {

        long result = number * number1;

        return result;
    }

    // Method to find division of 2 numbers.
    public long divide (long number, long number1) {

        long result = number / number1;

        return result;
    }

    // Main method to run java program.
    public static void main(String[] args) {

        // Calling method summarize().
        System.out.println(new Main().summarize(3L, 9L)); // Output: 12L

        // Calling method differentiate().
        System.out.println(new Main().differentiate(9L, 3L)); // Output: 6L

        // Calling method multiply().
        System.out.println(new Main().multiply(3L, 9L)); // Output: 27L

        // Calling method divide.
        System.out.println(new Main().divide(9L, 3L)); // Output: 3L

    }
}