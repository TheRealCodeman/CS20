/*

Program: Rectangle.java          Last Date of this Revision: December 4, 2026

Purpose: A class that models a rectangle and can report its area, perimeter and area formula,
         compare itself with another rectangle, and validate whole-number input.

IPO:
    Input:   A length and width passed to the constructor (both default to 2.00), and whole
             numbers typed into getValidInt().

    Process: Store the length and width in private instance variables, calculate the area
             (length * width) and perimeter (2 * length + 2 * width) on request, and re-prompt
             until a valid whole number is entered.

    Output:  The area, perimeter, the area formula, whether two rectangles are equal, a text
             description of the rectangle, and input-validation messages.

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE3120 Object-Oriented Programming 1

*/

package SkillBuilder;

import java.util.InputMismatchException;
import java.util.Scanner;

/** Rectangle class. */
public class Rectangle {
  // Private so the dimensions can only be read through getLength() and getWidth().
  private double length;
  private double width;

  private Scanner scanner = new Scanner(System.in);

  /*
   * Repeatable input-validation subprogram. Centralizes integer prompts, range restrictions, and
   * faulty-input handling, so TestRectangle can ask for both dimensions with one call each instead
   * of repeating a loop and try-catch block for every input.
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

      } catch (InputMismatchException e) {
        System.out.println("You cannot enter non-integers. Try again!\n");
        scanner.nextLine(); // Clears invalid input from the scanner buffer.
      }
    }
  }

  /**
   * Overloaded constructor.
   *
   * <p>pre: none
   *
   * <p>post: A Rectangle object created with specified length and width.
   */
  public Rectangle(double getLength, double getWidth) {
    length = getLength;
    width = getWidth;
  }

  /**
   * Default constructor.
   *
   * <p>pre: none
   *
   * <p>post: A Rectangle object created. Both dimensions initialized to 2.00.
   */
  public Rectangle() {
    length = 2.00;
    width = 2.00;
  }

  /**
   * Calculates the area of the rectangle.
   *
   * <p>pre: none
   *
   * <p>post: The area of the rectangle has been returned.
   */
  public double findArea() {
    return length * width;
  }

  /**
   * Displays the formula for the area of a rectangle.
   *
   * <p>pre: none
   *
   * <p>post: The formula for area of a rectangle has been displayed.
   */
  public void displayAreaFormula() {
    System.out.println("The formula for the area of a rectangle is a=W*H");
  }

  // PART 3 METHODS START (overridden again in TestRectangle)

  /**
   * Compares this rectangle with another object. Two rectangles are equal only when both the
   * lengths AND the widths match, so the condition uses && rather than |.
   *
   * <p>pre: c is a Rectangle.
   *
   * <p>post: true has been returned if both dimensions match, false otherwise.
   */
  @Override
  public boolean equals(Object c) {
    Rectangle testObj = (Rectangle) c;

    if (testObj.length == length && testObj.width == width) {
      return true;
    } else {
      return false;
    }
  }

  /*
   * Java requires objects that are equal to return the same hash code, so hashCode() is
   * overridden together with equals() and built from the same fields (length and width).
   */
  @Override
  public int hashCode() {
    return 31 * Double.hashCode(length) + Double.hashCode(width);
  }

  /**
   * Returns a String that represents the Rectangle object.
   *
   * <p>pre: none
   *
   * <p>post: A string representing the Rectangle object has been returned.
   */
  @Override
  public String toString() {
    double perimeter = 2 * (width + length);
    String rectString = "Your perimeter: " + perimeter;

    return rectString;
  }

  // PART 3 METHODS END

  /**
   * Calculates the perimeter of the rectangle.
   *
   * <p>pre: none
   *
   * <p>post: The perimeter of the rectangle has been returned.
   */
  public double findPerimeter() {
    return (2 * length) + (2 * width);
  }

  /**
   * Returns the length of the rectangle.
   *
   * <p>pre: none
   *
   * <p>post: The length has been returned.
   */
  public double getLength() {
    return length;
  }

  /**
   * Returns the width of the rectangle.
   *
   * <p>pre: none
   *
   * <p>post: The width has been returned.
   */
  public double getWidth() {
    return width;
  }
}
