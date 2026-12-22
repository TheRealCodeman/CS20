/*

Program: PrimeNumber.java          Last Date of this Revision: October 9, 2026

Purpose: An application that (a) prompts the user for a number and displays
 whether it is prime, then (b) prompts the user for two numbers and displays
 every prime number between them. A prime number is an integer greater than 1
 that is evenly divisible by only 1 and itself.

IPO:
 Input:   (a) one whole number
          (b) two whole numbers (the start and end of a range, in any order)
 Process: validate each input is a whole number, otherwise re-prompt
          (a) if the number is less than 2, it is not prime; otherwise use the
              % operator to find its smallest divisor from 2 up to its square
              root; if none divides evenly, the number is prime
          (b) put the two numbers in low-to-high order, then run the same prime
              check on every number from low to high (inclusive)
 Output:  (a) "n is prime" or "n is not prime" with the reason
          (b) the prime numbers in the range, 10 per line, and how many there are,
              or a message that the range has no prime numbers

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE2140 Second Language Programming 1

*/

package Mastery;

import java.util.Scanner;

public class PrimeNumber {

	// Attributes
	private static final int SMALLEST_PRIME = 2; // primes must be greater than 1
	private static final int PRIMES_PER_LINE = 10; // keeps long lists readable
	private static final Scanner scanner = new Scanner(System.in); // shared by all input methods

	public static void main(String[] args) {
		// Part (a): check one number
		System.out.println("Part A: Prime Check");
		displayPrimeCheck(
				getValidInt("Enter a whole number: ", Integer.MIN_VALUE, Integer.MAX_VALUE));

		// Part (b): list the primes between two numbers
		System.out.println("\nPart B: Primes Between Two Numbers");
		int first = getValidInt("Enter the first whole number: ", Integer.MIN_VALUE,
				Integer.MAX_VALUE);
		int second = getValidInt("Enter the second whole number: ", Integer.MIN_VALUE,
				Integer.MAX_VALUE);
		displayPrimesBetween(Math.min(first, second), Math.max(first, second));

		// Close scanner
		scanner.close();
	}

	/*
	 * Function: getValidInt Pre-condition: scanner is open; prompt describes the
	 * number to enter Post-condition: returns a whole number from min to max
	 * (re-prompts until valid)
	 */
	private static int getValidInt(String prompt, int min, int max) {
		while (true) {
			System.out.print(prompt);

			try {
				int value = scanner.nextInt();

				if (value >= min && value <= max) {
					return value;
				}

				System.out.println("That number was out of range.");

				System.out.println("Please enter a number between " + min + " and " + max + ".\n");

			} catch (java.util.InputMismatchException e) {
				System.out.println("You cannot enter non-integers. Try again!\n");

				scanner.nextLine(); // Clears invalid input from the scanner buffer.
			}
		}
	}

	/*
	 * Function: smallestDivisor Pre-condition: number >= 2 Post-condition: returns
	 * the smallest divisor of number that is 2 or more (returns number itself when
	 * number is prime)
	 */
	private static int smallestDivisor(int number) {
		// Only divisors up to the square root need checking: if number = a x b,
		// one of a or b is at most the square root.
		// divisor <= number / divisor avoids the int overflow of divisor * divisor.
		for (int divisor = SMALLEST_PRIME; divisor <= number / divisor; divisor++) {
			if (number % divisor == 0) {
				return divisor;
			}
		}
		return number;
	}

	/*
	 * Function: isPrime Pre-condition: none (any int) Post-condition: returns true
	 * only if number is greater than 1 and evenly divisible by only 1 and itself
	 */
	private static boolean isPrime(int number) {
		return number >= SMALLEST_PRIME && smallestDivisor(number) == number;
	}

	/*
	 * Procedure: displayPrimeCheck Pre-condition: none (any int) Post-condition:
	 * prints whether number is prime and why
	 */
	private static void displayPrimeCheck(int number) {
		if (number < SMALLEST_PRIME) {
			System.out.println(number + " is not prime: a prime number must be greater than 1.");
		} else {
			int divisor = smallestDivisor(number); // stored, because it is reused below
			if (divisor == number) {
				System.out.println(number + " is prime: it is evenly divisible by only 1 and itself.");
			} else {
				System.out.println(number + " is not prime: it is evenly divisible by " + divisor + " (" + number
						+ " % " + divisor + " = 0).");
			}
		}
	}

	/*
	 * Procedure: displayPrimesBetween Pre-condition: low <= high Post-condition:
	 * prints every prime from low to high (inclusive), 10 per line, and how many
	 * there are, or a message if there are none
	 */
	private static void displayPrimesBetween(int low, int high) {
		System.out.println("Prime numbers from " + low + " to " + high + ":");
		int count = 0;

		// Start at 2 at the lowest, since nothing below 2 can be prime.
		// A long counter avoids overflow when high is the largest int.
		for (long number = Math.max(low, SMALLEST_PRIME); number <= high; number++) {
			if (isPrime((int) number)) {
				count++;
				System.out.print(number + (count % PRIMES_PER_LINE == 0 ? "\n" : " "));
			}
		}

		if (count == 0) {
			System.out.println("There are no prime numbers from " + low + " to " + high + ".");
		} else {
			System.out.println((count % PRIMES_PER_LINE == 0 ? "" : "\n") + "Total: " + count + " prime number"
					+ (count == 1 ? "" : "s") + ".");
		}
	}
}

/*
 * Screen Dump
 * 
 * Test Case 1: Successful output, (a) prime number and (b) normal range Part A:
 * Prime Check Enter a whole number: 7 7 is prime: it is evenly divisible by
 * only 1 and itself.
 * 
 * Part B: Primes Between Two Numbers Enter the first whole number: 10 Enter the
 * second whole number: 30 Prime numbers from 10 to 30: 11 13 17 19 23 29 Total:
 * 6 prime numbers.
 * 
 * Test Case 2: Successful output, (a) not prime and (b) range entered in
 * reverse order Part A: Prime Check Enter a whole number: 9 9 is not prime: it
 * is evenly divisible by 3 (9 % 3 = 0).
 * 
 * Part B: Primes Between Two Numbers Enter the first whole number: 30 Enter the
 * second whole number: 10 Prime numbers from 10 to 30: 11 13 17 19 23 29 Total:
 * 6 prime numbers.
 * 
 * Test Case 3: Boundary held, (a) smallest prime and (b) range with no primes
 * Part A: Prime Check Enter a whole number: 2 2 is prime: it is evenly
 * divisible by only 1 and itself.
 * 
 * Part B: Primes Between Two Numbers Enter the first whole number: 24 Enter the
 * second whole number: 28 Prime numbers from 24 to 28: There are no prime
 * numbers from 24 to 28.
 * 
 * Test Case 4: Boundary broken, (a) 1 is not greater than 1 and (b) range
 * starting below 2 Part A: Prime Check Enter a whole number: 1 1 is not prime:
 * a prime number must be greater than 1.
 * 
 * Part B: Primes Between Two Numbers Enter the first whole number: -5 Enter the
 * second whole number: 5 Prime numbers from -5 to 5: 2 3 5 Total: 3 prime
 * numbers.
 * 
 * Test Case 5: Boundary broken, (a) negative number and (b) both numbers the
 * same Part A: Prime Check Enter a whole number: -7 -7 is not prime: a prime
 * number must be greater than 1.
 * 
 * Part B: Primes Between Two Numbers Enter the first whole number: 7 Enter the
 * second whole number: 7 Prime numbers from 7 to 7: 7 Total: 1 prime number.
 * 
 * Test Case 6: Illogical inputs (abc, 2.5, x) rejected, then valid inputs (0, 1
 * to 100) Part A: Prime Check Enter a whole number: abc You cannot enter
 * non-integers. Try again! Enter a whole number: 2.5 You cannot enter
 * non-integers. Try again! Enter a whole number: 0 0 is not prime: a prime
 * number must be greater than 1.
 * 
 * Part B: Primes Between Two Numbers Enter the first whole number: x You cannot
 * enter non-integers. Try again! Enter the first whole number: 1 Enter the
 * second whole number: 100 Prime numbers from 1 to 100: 2 3 5 7 11 13 17 19 23
 * 29 31 37 41 43 47 53 59 61 67 71 73 79 83 89 97 Total: 25 prime numbers.
 * 
 * Test Case 7: Boundary held, largest possible int (2147483647) with no
 * overflow Part A: Prime Check Enter a whole number: 2147483647 2147483647 is
 * prime: it is evenly divisible by only 1 and itself.
 * 
 * Part B: Primes Between Two Numbers Enter the first whole number: 2147483600
 * Enter the second whole number: 2147483647 Prime numbers from 2147483600 to
 * 2147483647: 2147483629 2147483647 Total: 2 prime numbers.
 * 
 */
