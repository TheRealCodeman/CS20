package SkillBuilder;

import java.text.DecimalFormat;
import java.util.Scanner;

public class TimeConverter {

	private static final int MINUTES_PER_HOUR = 60;
	private static final int HOURS_PER_DAY = 24;
	private static final int EXIT_CHOICE = 5; // last menu option
	private static final int MAX_AMOUNT = 1_000_000_000; // keeps results readable
	private static final DecimalFormat FORMAT = new DecimalFormat("#,##0.####");
	private static final Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		int choice = getMenuChoice();

		// Repeat until the user chooses to exit
		while (choice != EXIT_CHOICE) {
			switch (choice) {
				case 1:
					double hours = getValidDouble("Enter the number of hours: ", 0, MAX_AMOUNT);
					displayResult(hours, "hour", hoursToMinutes(hours), "minute");
					break;
				case 2:
					double days = getValidDouble("Enter the number of days: ", 0, MAX_AMOUNT);
					displayResult(days, "day", daysToHours(days), "hour");
					break;
				case 3:
					double minutes = getValidDouble("Enter the number of minutes: ", 0, MAX_AMOUNT);
					displayResult(minutes, "minute", minutesToHours(minutes), "hour");
					break;
				default: // 4, the only other choice getMenuChoice() allows
					double hoursForDays = getValidDouble("Enter the number of hours: ", 0, MAX_AMOUNT);
					displayResult(hoursForDays, "hour", hoursToDays(hoursForDays), "day");
					break;
			}
			choice = getMenuChoice();
		}

		System.out.println("Goodbye.");

		scanner.close();
	}

	// Shows the menu and returns a valid choice from 1 to 5
	private static int getMenuChoice() {
		System.out.println("\n1. Hours to minutes");
		System.out.println("2. Days to hours");
		System.out.println("3. Minutes to hours");
		System.out.println("4. Hours to days");
		System.out.println("5. Exit");

		return getValidInt("Choose an option (1 to 5): ", 1, EXIT_CHOICE);
	}

	// Returns a whole number from min to max (re-prompts until valid)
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

	// Returns a number from min to max (re-prompts until valid; NaN is rejected too)
	private static double getValidDouble(String prompt, int min, int max) {
		while (true) {
			System.out.print(prompt);

			try {
				double value = scanner.nextDouble();

				if (value >= min && value <= max) {
					return value;
				}

				System.out.println("That number was out of range.");

				System.out.println("Please enter a number between " + min + " and " + max + ".\n");

			} catch (java.util.InputMismatchException e) {
				System.out.println("You cannot enter non-numbers. Try again!\n");

				scanner.nextLine(); // Clears invalid input from the scanner buffer.
			}
		}
	}

	// Converts hours to minutes
	private static double hoursToMinutes(double hours) {
		return hours * MINUTES_PER_HOUR;
	}

	// Converts days to hours
	private static double daysToHours(double days) {
		return days * HOURS_PER_DAY;
	}

	// Converts minutes to hours
	private static double minutesToHours(double minutes) {
		return minutes / MINUTES_PER_HOUR;
	}

	// Converts hours to days
	private static double hoursToDays(double hours) {
		return hours / HOURS_PER_DAY;
	}

	// Prints the original amount and the converted amount with their units
	private static void displayResult(double amount, String fromUnit, double result, String toUnit) {
		String from = FORMAT.format(amount) + " " + unitName(amount, fromUnit);
		String to = FORMAT.format(result) + " " + unitName(result, toUnit);
		System.out.println(from + " = " + to);
	}

	// Returns the unit name, adding an "s" unless the value is exactly 1
	private static String unitName(double value, String unit) {
		return value == 1 ? unit : unit + "s";
	}
}
