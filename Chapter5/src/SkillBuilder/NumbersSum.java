package SkillBuilder;

import java.util.Scanner;

public class NumbersSum {

	// Scanner shared by the input-validation method
	private static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {

		// Prompt the user for a number (1 or more, so there is something to sum)
		int number = getValidInt("Enter a number: ", 1, Integer.MAX_VALUE);

		int sum = 0;

		// Display numbers from 1 to the entered number and calculate the sum
		System.out.println("Numbers:");
		for (int i = 1; i <= number; i++) {
			System.out.println(i);
			sum += i;
		}

		// Display the sum below the numbers
		System.out.println("Sum: " + sum);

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

}
