/*

Program: MetricConversion.java          Last Date of this Revision: October 10, 2026

Purpose: An application that displays a menu of English-to-metric and
 metric-to-English length conversions, prompts the user to choose one, and
 displays the result. Each conversion has its own method, and the menu repeats
 until the user chooses to exit.

IPO:
 Input:   a menu choice (1 to 9)
          a length to convert (a number from 0 to 1,000,000,000)
 Process: validate the menu choice is a whole number from 1 to 9, otherwise re-prompt
          validate the length is a number from 0 to 1,000,000,000, otherwise re-prompt
          1. inches to centimeters:  inches x 2.54
          2. centimeters to inches:  centimeters / 2.54
          3. feet to centimeters:    feet x 30
          4. centimeters to feet:    centimeters / 30
          5. yards to meters:        yards x 0.91
          6. meters to yards:        meters / 0.91
          7. miles to kilometers:    miles x 1.6
          8. kilometers to miles:    kilometers / 1.6
          9. exit
 Output:  the original length and the converted length with their units
          (up to 4 decimal places, trailing zeros removed, singular units for
          exactly 1), or a goodbye message

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE2140 Second Language Programming 1

*/

package Mastery;

import java.text.DecimalFormat;
import java.util.Scanner;

public class MetricConversion {

	// Attributes (conversion factors from the assignment)
	private static final double CM_PER_INCH = 2.54;
	private static final double CM_PER_FOOT = 30;
	private static final double M_PER_YARD = 0.91;
	private static final double KM_PER_MILE = 1.6;
	private static final int EXIT_CHOICE = 9; // last menu option
	private static final int MAX_LENGTH = 1_000_000_000; // keeps results readable
	private static final DecimalFormat FORMAT = new DecimalFormat("#,##0.####"); // no trailing 0s
	private static final Scanner scanner = new Scanner(System.in); // shared by all input methods

	public static void main(String[] args) {
		int choice = getMenuChoice();

		// Repeat until the user chooses to exit
		while (choice != EXIT_CHOICE) {
			double length = getValidDouble("Enter the length to convert: ", 0, MAX_LENGTH);

			switch (choice) {
			case 1:
				displayResult(length, "inch", "inches", inchesToCentimeters(length), "centimeter", "centimeters");
				break;
			case 2:
				displayResult(length, "centimeter", "centimeters", centimetersToInches(length), "inch", "inches");
				break;
			case 3:
				displayResult(length, "foot", "feet", feetToCentimeters(length), "centimeter", "centimeters");
				break;
			case 4:
				displayResult(length, "centimeter", "centimeters", centimetersToFeet(length), "foot", "feet");
				break;
			case 5:
				displayResult(length, "yard", "yards", yardsToMeters(length), "meter", "meters");
				break;
			case 6:
				displayResult(length, "meter", "meters", metersToYards(length), "yard", "yards");
				break;
			case 7:
				displayResult(length, "mile", "miles", milesToKilometers(length), "kilometer", "kilometers");
				break;
			default: // 8, the only other choice getMenuChoice() allows
				displayResult(length, "kilometer", "kilometers", kilometersToMiles(length), "mile", "miles");
				break;
			}
			choice = getMenuChoice();
		}

		System.out.println("Goodbye.");

		// Close scanner
		scanner.close();
	}

	/*
	 * Function: getMenuChoice Pre-condition: none Post-condition: displays the menu
	 * and returns a whole number from 1 to 9 (getValidInt re-prompts until one is
	 * entered)
	 */
	private static int getMenuChoice() {
		System.out.println("\n1. Inches to centimeters    2. Centimeters to inches");
		System.out.println("3. Feet to centimeters      4. Centimeters to feet");
		System.out.println("5. Yards to meters          6. Meters to yards");
		System.out.println("7. Miles to kilometers      8. Kilometers to miles");
		System.out.println("9. Exit");

		return getValidInt("Choose a conversion (1 to 9): ", 1, EXIT_CHOICE);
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
	 * Function: getValidDouble Pre-condition: scanner is open; prompt describes
	 * the number to enter Post-condition: returns a number from min to max
	 * (re-prompts until valid; NaN fails both comparisons, so it is rejected)
	 */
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

	/*
	 * Function: inchesToCentimeters Pre-condition: inches >= 0 Post-condition:
	 * returns inches x 2.54
	 */
	private static double inchesToCentimeters(double inches) {
		return inches * CM_PER_INCH;
	}

	/*
	 * Function: centimetersToInches Pre-condition: centimeters >= 0 Post-condition:
	 * returns centimeters / 2.54
	 */
	private static double centimetersToInches(double centimeters) {
		return centimeters / CM_PER_INCH;
	}

	/*
	 * Function: feetToCentimeters Pre-condition: feet >= 0 Post-condition: returns
	 * feet x 30
	 */
	private static double feetToCentimeters(double feet) {
		return feet * CM_PER_FOOT;
	}

	/*
	 * Function: centimetersToFeet Pre-condition: centimeters >= 0 Post-condition:
	 * returns centimeters / 30
	 */
	private static double centimetersToFeet(double centimeters) {
		return centimeters / CM_PER_FOOT;
	}

	/*
	 * Function: yardsToMeters Pre-condition: yards >= 0 Post-condition: returns
	 * yards x 0.91
	 */
	private static double yardsToMeters(double yards) {
		return yards * M_PER_YARD;
	}

	/*
	 * Function: metersToYards Pre-condition: meters >= 0 Post-condition: returns
	 * meters / 0.91
	 */
	private static double metersToYards(double meters) {
		return meters / M_PER_YARD;
	}

	/*
	 * Function: milesToKilometers Pre-condition: miles >= 0 Post-condition: returns
	 * miles x 1.6
	 */
	private static double milesToKilometers(double miles) {
		return miles * KM_PER_MILE;
	}

	/*
	 * Function: kilometersToMiles Pre-condition: kilometers >= 0 Post-condition:
	 * returns kilometers / 1.6
	 */
	private static double kilometersToMiles(double kilometers) {
		return kilometers / KM_PER_MILE;
	}

	/*
	 * Procedure: displayResult Pre-condition: each unit is given in its singular
	 * and plural form Post-condition: prints "length unit(s) = result unit(s)",
	 * using the singular form only when the number displays as 1 (e.g., 1 foot, 2
	 * feet)
	 */
	private static void displayResult(double length, String fromOne, String fromMany, double result, String toOne,
			String toMany) {
		String shownLength = FORMAT.format(length);
		String shownResult = FORMAT.format(result); // stored, because it decides the unit too
		System.out.println(shownLength + " " + (shownLength.equals("1") ? fromOne : fromMany) + " = " + shownResult
				+ " " + (shownResult.equals("1") ? toOne : toMany));
	}
}

/*
 * Screen Dump
 * 
 * Test Case 1: Successful output, English to metric (all four conversions),
 * then exit 1. Inches to centimeters 2. Centimeters to inches 3. Feet to
 * centimeters 4. Centimeters to feet 5. Yards to meters 6. Meters to yards 7.
 * Miles to kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to
 * 9): 1 Enter the length to convert: 12 12 inches = 30.48 centimeters
 * 
 * 1. Inches to centimeters 2. Centimeters to inches 3. Feet to centimeters 4.
 * Centimeters to feet 5. Yards to meters 6. Meters to yards 7. Miles to
 * kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to 9): 3
 * Enter the length to convert: 3 3 feet = 90 centimeters
 * 
 * 1. Inches to centimeters 2. Centimeters to inches 3. Feet to centimeters 4.
 * Centimeters to feet 5. Yards to meters 6. Meters to yards 7. Miles to
 * kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to 9): 5
 * Enter the length to convert: 100 100 yards = 91 meters
 * 
 * 1. Inches to centimeters 2. Centimeters to inches 3. Feet to centimeters 4.
 * Centimeters to feet 5. Yards to meters 6. Meters to yards 7. Miles to
 * kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to 9): 7
 * Enter the length to convert: 26.2 26.2 miles = 41.92 kilometers
 * 
 * 1. Inches to centimeters 2. Centimeters to inches 3. Feet to centimeters 4.
 * Centimeters to feet 5. Yards to meters 6. Meters to yards 7. Miles to
 * kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to 9): 9
 * Goodbye.
 * 
 * Test Case 2: Successful output, metric to English (all four), with singular
 * units for exactly 1 1. Inches to centimeters 2. Centimeters to inches 3. Feet
 * to centimeters 4. Centimeters to feet 5. Yards to meters 6. Meters to yards
 * 7. Miles to kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1
 * to 9): 2 Enter the length to convert: 30.48 30.48 centimeters = 12 inches
 * 
 * 1. Inches to centimeters 2. Centimeters to inches 3. Feet to centimeters 4.
 * Centimeters to feet 5. Yards to meters 6. Meters to yards 7. Miles to
 * kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to 9): 4
 * Enter the length to convert: 45 45 centimeters = 1.5 feet
 * 
 * 1. Inches to centimeters 2. Centimeters to inches 3. Feet to centimeters 4.
 * Centimeters to feet 5. Yards to meters 6. Meters to yards 7. Miles to
 * kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to 9): 6
 * Enter the length to convert: 0.91 0.91 meters = 1 yard
 * 
 * 1. Inches to centimeters 2. Centimeters to inches 3. Feet to centimeters 4.
 * Centimeters to feet 5. Yards to meters 6. Meters to yards 7. Miles to
 * kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to 9): 8
 * Enter the length to convert: 1.6 1.6 kilometers = 1 mile
 * 
 * 1. Inches to centimeters 2. Centimeters to inches 3. Feet to centimeters 4.
 * Centimeters to feet 5. Yards to meters 6. Meters to yards 7. Miles to
 * kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to 9): 9
 * Goodbye.
 * 
 * Test Case 3: Boundaries held, smallest (0) and largest (1,000,000,000)
 * lengths 1. Inches to centimeters 2. Centimeters to inches 3. Feet to
 * centimeters 4. Centimeters to feet 5. Yards to meters 6. Meters to yards 7.
 * Miles to kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to
 * 9): 1 Enter the length to convert: 0 0 inches = 0 centimeters
 * 
 * 1. Inches to centimeters 2. Centimeters to inches 3. Feet to centimeters 4.
 * Centimeters to feet 5. Yards to meters 6. Meters to yards 7. Miles to
 * kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to 9): 7
 * Enter the length to convert: 1000000000 1,000,000,000 miles = 1,600,000,000
 * kilometers
 * 
 * 1. Inches to centimeters 2. Centimeters to inches 3. Feet to centimeters 4.
 * Centimeters to feet 5. Yards to meters 6. Meters to yards 7. Miles to
 * kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to 9): 2
 * Enter the length to convert: 1000000000 1,000,000,000 centimeters =
 * 393,700,787.4016 inches
 * 
 * 1. Inches to centimeters 2. Centimeters to inches 3. Feet to centimeters 4.
 * Centimeters to feet 5. Yards to meters 6. Meters to yards 7. Miles to
 * kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to 9): 9
 * Goodbye.
 * 
 * Test Case 4: Boundaries broken and illogical inputs, then valid input 1.
 * Inches to centimeters 2. Centimeters to inches 3. Feet to centimeters 4.
 * Centimeters to feet 5. Yards to meters 6. Meters to yards 7. Miles to
 * kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to 9): 0
 * That number was out of range. Please enter a number between 1 and 9. Choose a
 * conversion (1 to 9): 10 That number was out of range. Please enter a number
 * between 1 and 9. Choose a conversion (1 to 9): abc You cannot enter
 * non-integers. Try again! Choose a conversion (1 to 9): 3.5 You cannot enter
 * non-integers. Try again! Choose a conversion (1 to 9): 3 Enter the length to
 * convert: -1 That number was out of range. Please enter a number between 0 and
 * 1000000000. Enter the length to convert: xyz You cannot enter non-numbers.
 * Try again! Enter the length to convert: NaN That number was out of range.
 * Please enter a number between 0 and 1000000000. Enter the length to convert:
 * Infinity That number was out of range. Please enter a number between 0 and
 * 1000000000. Enter the length to convert: 1000000001 That number was out of
 * range. Please enter a number between 0 and 1000000000. Enter the length to
 * convert: 0 0 feet = 0 centimeters
 * 
 * 1. Inches to centimeters 2. Centimeters to inches 3. Feet to centimeters 4.
 * Centimeters to feet 5. Yards to meters 6. Meters to yards 7. Miles to
 * kilometers 8. Kilometers to miles 9. Exit Choose a conversion (1 to 9): 9
 * Goodbye.
 * 
 */
