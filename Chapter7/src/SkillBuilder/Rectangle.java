package SkillBuilder;

import java.util.Scanner;

public class Rectangle {
	double length;
	double width;

	private Scanner scanner = new Scanner(System.in);

	/*
	 * Repeatable input-validation subprogram.
	 * Centralizes integer prompts, range restrictions, and faulty-input handling.
	 */
	int getValidInt(String prompt, int min, int max) {
		while (true) {
			System.out.print(prompt);

			try {
				int value = scanner.nextInt();

				if (value >= min && value <= max) {
					return value;
				}

				System.out.println("That number wasn't mapped to anything.");
				System.out.println("Please enter a number between " + min + " and " + max + ".\n");

			} catch (java.util.InputMismatchException e) {
				System.out.println("You cannot enter non-integers. Try again!\n");
				scanner.nextLine(); // Clears invalid input from the scanner buffer.
			}
		}
	}

	/**
	 * Overloaded constructor
	 * pre: none
	 * post: A Rectangle object created with specified length and width.
	 */
	public Rectangle(double getLength, double getWidth) {
		length = getLength;
		width = getWidth;
	}

	/**
	 * Default constructor
	 * pre: none
	 * post: A Rectangle object created. Both dimensions initialized to 2.00.
	 */
	public Rectangle() {
		length = 2.00;
		width = 2.00;
	}

	/**
	 * Calculates the area of the rectangle.
	 * pre: none
	 * post: The area of the rectangle has been returned.
	 */
	public double findArea() {
		return length * width;
	}

	/**
	 * Displays the formula for the area of a rectangle.
	 * pre: none
	 * post: The formula for area of a rectangle has been displayed.
	 */
	public void displayAreaFormula() {
		System.out.println("The formula for the area of a rectangle is a=W*H");
	}

	// PART 3 METHODS START (Intentionally faulty in base class to be overridden in TestRectangle)
	public boolean equals(Object c) {
		Rectangle testObj = (Rectangle) c;

		if (testObj.length == length | testObj.width == width) {
			return false; // Intentionally faulty so overriding in TestRectangle demonstrates the fix
		} else {
			return true;
		}
	}

	/**
	 * Returns a String that represents the Rectangle object.
	 * pre: none
	 * post: A string representing the Rectangle object has been returned.
	 */
	public String toString() {
		double perimeter = 2 * (width + length);
		String rectString = "Your perimeter: " + perimeter;

		return rectString;
	}
	// PART 3 METHODS END

	/**
	 * Calculates the perimeter of the rectangle.
	 * pre: none
	 * post: The perimeter of the rectangle has been returned.
	 */
	public double findPerimeter() {
		return (2 * length) + (2 * width);
	}
}
