/*

Program: TestRectangle.java          Last Date of this Revision: December 4, 2026

Purpose: An application that creates a user-sized Rectangle and a default Rectangle and tests
         their area, perimeter, area-formula, equals() and toString() methods.

IPO:
    Input:   A length and a width (whole numbers of at least 1). Reject non-integers and numbers
             below 1, then re-prompt.

    Process: Validate the two dimensions, create one Rectangle with them and one default 2.00 x
             2.00 Rectangle (overriding equals() and toString() on both), calculate the area and
             perimeter, display the area formula, and compare the two rectangles.

    Output:  The area and perimeter, the area formula, whether the two rectangles are equal, the
             perimeter of each rectangle, and input-validation messages.

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE3120 Object-Oriented Programming 1

*/

package SkillBuilder;

/** Tests the Rectangle class with two objects that override equals() and toString(). */
public class TestRectangle {

  public static void main(String[] args) {
    /*
     * Create default rect2 first (2.00 x 2.00) with overridden equals and toString. The anonymous
     * subclasses read the dimensions through getLength() and getWidth() because length and width
     * are private to Rectangle.
     */
    Rectangle rect2 =
        new Rectangle() {
          @Override
          public boolean equals(Object c) {
            // Checking the type first prevents a ClassCastException if c is not a Rectangle.
            if (!(c instanceof Rectangle)) {
              return false;
            }
            Rectangle testObj = (Rectangle) c;

            if (testObj.getLength() == getLength() && testObj.getWidth() == getWidth()) {
              return true;
            } else {
              return false;
            }
          }

          @Override
          public String toString() {
            double perimeter = 2 * (getWidth() + getLength());
            String rectString = "Bot perimeter: " + perimeter;

            return rectString;
          }
        };

    // Use rect2 to validate user input before constructing rect1
    double input1 = rect2.getValidInt("Part 1:\nEnter a length:\n", 1, Integer.MAX_VALUE);
    double input2 = rect2.getValidInt("Enter a width:", 1, Integer.MAX_VALUE);

    // Part 3 done with overriding on rect1
    Rectangle rect1 =
        new Rectangle(input1, input2) {
          @Override
          public boolean equals(Object c) {
            // Checking the type first prevents a ClassCastException if c is not a Rectangle.
            if (!(c instanceof Rectangle)) {
              return false;
            }
            Rectangle testObj = (Rectangle) c;

            if (testObj.getLength() == getLength() && testObj.getWidth() == getWidth()) {
              return true;
            } else {
              return false;
            }
          }

          @Override
          public String toString() {
            double perimeter = 2 * (getWidth() + getLength());
            String rectString = "Perimeter: " + perimeter;

            return rectString;
          }
        };

    System.out.println(
        "\nYour area is: " + rect1.findArea() + "\nYour perimeter: " + rect1.findPerimeter());
    System.out.println("\nPart 2: ");
    rect1.displayAreaFormula();

    System.out.println("\nPart 3:");
    if (rect1.equals(rect2)) {
      System.out.println("Objects are equal.");
    } else {
      System.out.println("Objects are not equal.");
    }

    System.out.println(rect1);
    System.out.println(rect2);
  }
}

/*
 * Screen Dump
 *
 *
 * Test Case 1: Successful output - Rectangle different from the default
 *
 * Part 1: Enter a length: 5 Enter a width: 3
 *
 * Your area is: 15.0 Your perimeter: 16.0
 *
 * Part 2: The formula for the area of a rectangle is a=W*H
 *
 * Part 3: Objects are not equal. Perimeter: 16.0 Bot perimeter: 8.0
 *
 *
 * Test Case 2: Boundary held - Rectangle equal to the default
 *
 * Part 1: Enter a length: 2 Enter a width: 2
 *
 * Your area is: 4.0 Your perimeter: 8.0
 *
 * Part 2: The formula for the area of a rectangle is a=W*H
 *
 * Part 3: Objects are equal. Perimeter: 8.0 Bot perimeter: 8.0
 *
 *
 * Test Case 3: Illogical input - Zero, letters, then a valid size
 *
 * Part 1: Enter a length: 0 That number wasn't mapped to anything. Please
 * enter a number between 1 and 2147483647.
 *
 * Part 1: Enter a length: abc You cannot enter non-integers. Try again!
 *
 * Part 1: Enter a length: 2 Enter a width: 7
 *
 * Your area is: 14.0 Your perimeter: 18.0
 *
 * Part 2: The formula for the area of a rectangle is a=W*H
 *
 * Part 3: Objects are not equal. Perimeter: 18.0 Bot perimeter: 8.0
 *
 *
 */
