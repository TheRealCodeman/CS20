package SkillBuilder;

import java.text.DecimalFormat;
import java.util.InputMismatchException;
import java.util.Scanner;

public class TimeConverter {

	private static final int MINUTES_PER_HOUR = 60;
	private static final int HOURS_PER_DAY = 24;
	private static final int EXIT_CHOICE = 5; // last menu option
	private static final double MAX_AMOUNT = 1_000_000_000; // keeps results readable
	private static final DecimalFormat FORMAT = new DecimalFormat("#,##0.####");
	private static final Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		int choice = getMenuChoice();

		// Repeat until the user chooses to exit
		while (choice != EXIT_CHOICE) {
			switch (choice) {
				case 1:
					double hours = getAmount("Enter the number of hours: ");
					displayResult(hours, "hour", hoursToMinutes(hours), "minute");
					break;
				case 2:
					double days = getAmount("Enter the number of days: ");
					displayResult(days, "day", daysToHours(days), "hour");
					break;
				case 3:
					double minutes = getAmount("Enter the number of minutes: ");
					displayResult(minutes, "minute", minutesToHours(minutes), "hour");
					break;
				default: // 4, the only other choice getMenuChoice() allows
					double hoursForDays = getAmount("Enter the number of hours: ");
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

		while (true) {
			try {
				System.out.print("Choose an option (1 to 5): ");
				int choice = scanner.nextInt();

				if (choice >= 1 && choice <= EXIT_CHOICE) {
					return choice;
				}
				System.out.println("Option must be a whole number from 1 to 5. Re-enter: ");
			} catch (InputMismatchException e) {
				System.out.println("Option must be a whole number from 1 to 5. Re-enter: ");
				scanner.nextLine(); // clear the bad input
			}
		}
	}

	// Returns a valid amount from 0 to 1,000,000,000
	private static double getAmount(String prompt) {
		while (true) {
			try {
				System.out.print(prompt);
				double amount = scanner.nextDouble();

				// NaN fails both comparisons, so it is rejected too
				if (amount >= 0 && amount <= MAX_AMOUNT) {
					return amount;
				}
				System.out.println("Amount must be a number from 0 to 1,000,000,000. Re-enter: ");
			} catch (InputMismatchException e) {
				System.out.println("Cannot use letters or other symbols in place of a number. Re-enter: ");
				scanner.nextLine(); // clear the bad input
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
