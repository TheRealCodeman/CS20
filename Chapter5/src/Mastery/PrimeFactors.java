/*

Program: PrimeFactors.java          Last Date of this Revision: October 9, 2026

Purpose: An application that prompts the user for a positive integer and
 displays that integer's prime factors. By the Fundamental Theorem of
 Arithmetic, every positive integer is the product of a set of prime numbers
 (e.g., 140 = 2 * 2 * 5 * 7).

IPO:
 Input:   one positive integer (1 or more)
 Process: validate the input is a whole number of 1 or more, otherwise re-prompt
          Initialize a counter to 2
          while the counter is less than or equal to the number
              if the counter divides the number evenly (number % counter == 0)
                  display the counter
                  divide the number by the counter to get a new number
              else
                  increment counter by 1
 Output:  the prime factors, separated by commas, and a check line showing that
          they multiply back to the original number (1 has no prime factors)

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE2110 Second Language Programming 1

*/

package Mastery;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PrimeFactors {

	// Attributes
	private static final int FIRST_PRIME = 2; // the counter starts at the smallest prime
	private static final Scanner scanner = new Scanner(System.in); // shared by all input methods

	public static void main(String[] args) {
		// Input, then process and output
		displayPrimeFactors(getPositiveInteger("Enter a positive integer: "));

		// Close scanner
		scanner.close();
	}

	/*
	 * Function: getPositiveInteger Pre-condition: prompt describes the number to
	 * enter Post-condition: returns a whole number of 1 or more (re-prompts until
	 * one is entered)
	 */
	private static int getPositiveInteger(String prompt) {
		// User-input debugging
		while (true) {
			try {
				// User prompt
				System.out.print(prompt);
				int value = scanner.nextInt();

				// Verify number is within allowed range
				if (value >= 1) {
					return value;
				}
				System.out.println("Number must be a positive integer (1 or more). Re-enter: ");
			} catch (InputMismatchException e) {
				// Log input-error and clear the bad input from the Scanner buffer
				System.out.println("Must be a whole number up to 2147483647. Cannot use decimals or other symbols. "
						+ "Re-enter: ");
				scanner.nextLine();
			}
		}
	}

	/*
	 * Procedure: displayPrimeFactors Pre-condition: original >= 1 Post-condition:
	 * prints every prime factor of original in increasing order, then a check line
	 * showing the factors multiply back to original
	 */
	private static void displayPrimeFactors(int original) {
		// 1 is the product of an empty set of primes, so it has no prime factors
		if (original == 1) {
			System.out.println("1 has no prime factors: it is not prime, and it is the product of no " + "primes.");
			return;
		}

		// The pseudocode divides the number down, so work on a copy and keep the
		// original
		int number = original;
		StringBuilder check = new StringBuilder(); // stored, because it is printed after the loop

		System.out.print("The prime factors of " + original + " are: ");

		// Pseudocode: initialize a counter to 2
		int counter = FIRST_PRIME;

		// Pseudocode: while the counter is less than or equal to the number
		while (counter <= number) {
			if (number % counter == 0) {
				// Pseudocode: display the counter
				System.out.print((check.length() == 0 ? "" : ", ") + counter);
				check.append(check.length() == 0 ? "" : " * ").append(counter);

				// Pseudocode: divide the number by the counter to get a new number
				number /= counter;
			} else {
				// Pseudocode: increment counter by 1
				counter++;
			}
		}

		// A single factor means the original number is prime
		System.out.println(original == counter ? " (" + original + " is prime)" : "");
		System.out.println("Check: " + check + " = " + original);
	}
}

/*
 * Screen Dump
 * 
 * Test Case 1: Successful output, the assignment's example (140) Enter a
 * positive integer: 140 The prime factors of 140 are: 2, 2, 5, 7 Check: 2 * 2 *
 * 5 * 7 = 140
 * 
 * Test Case 2: Successful output, repeated factors (360) Enter a positive
 * integer: 360 The prime factors of 360 are: 2, 2, 2, 3, 3, 5 Check: 2 * 2 * 2
 * * 3 * 3 * 5 = 360
 * 
 * Test Case 3: Successful output, a prime number (13) Enter a positive integer:
 * 13 The prime factors of 13 are: 13 (13 is prime) Check: 13 = 13
 * 
 * Test Case 4: Boundary held, smallest prime (2) Enter a positive integer: 2
 * The prime factors of 2 are: 2 (2 is prime) Check: 2 = 2
 * 
 * Test Case 5: Boundary held, smallest positive integer (1) Enter a positive
 * integer: 1 1 has no prime factors: it is not prime, and it is the product of
 * no primes.
 * 
 * Test Case 6: Illogical inputs (-5, abc, 0, 4.5, 9999999999), then valid input
 * (1001) Enter a positive integer: -5 Number must be a positive integer (1 or
 * more). Re-enter: Enter a positive integer: abc Must be a whole number up to
 * 2147483647. Cannot use decimals or other symbols. Re-enter: Enter a positive
 * integer: 0 Number must be a positive integer (1 or more). Re-enter: Enter a
 * positive integer: 4.5 Must be a whole number up to 2147483647. Cannot use
 * decimals or other symbols. Re-enter: Enter a positive integer: 9999999999
 * Must be a whole number up to 2147483647. Cannot use decimals or other
 * symbols. Re-enter: Enter a positive integer: 1001 The prime factors of 1001
 * are: 7, 11, 13 Check: 7 * 11 * 13 = 1001
 * 
 * Test Case 7: Boundary held, largest possible int (2147483647, prime) with no
 * overflow Enter a positive integer: 2147483647 The prime factors of 2147483647
 * are: 2147483647 (2147483647 is prime) Check: 2147483647 = 2147483647
 * 
 * Test Case 8: Successful output, one below the largest int (2147483646, many
 * factors) Enter a positive integer: 2147483646 The prime factors of 2147483646
 * are: 2, 3, 3, 7, 11, 31, 151, 331 Check: 2 * 3 * 3 * 7 * 11 * 31 * 151 * 331
 * = 2147483646
 * 
 */
