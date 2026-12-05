/*

Program: TestCircle.java          Last Date of this Revision: December 4, 2026

Purpose: An application that creates two Circle objects and tests their accessor, circumference,
         area-formula, equals() and toString() methods.

IPO:
    Input:   None (the radii 3 and 4 are passed to the overloaded constructor).

    Process: Create two Circle objects with different radii (overriding equals() and toString() on
             the first), read the radius and circumference, display the area formula, compare the
             two circles and print each one.

    Output:  The radius, the circumference, the area formula, whether the circles are equal, and a
             description of each circle.

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE3120 Object-Oriented Programming 1

*/

package SkillBuilder;

import java.util.Scanner;

/** Tests the Circle class, including an object that overrides equals() and toString(). */
public class TestCircle {

  public static void main(String[] args) {
    // Copy and paste appropriate parts of this main method back to original file to add part 3:

    Scanner scanner = new Scanner(System.in);

    /*
     * spot1 is created from an anonymous subclass of Circle so it can override equals() and
     * toString() for this object only. It reads the radius through getRadius() because radius is
     * private to Circle.
     */
    Circle spot1 =
        new Circle(3) {
          @Override
          public boolean equals(Object c) {
            Circle testObj = (Circle) c;

            if (testObj.getRadius() == getRadius()) {
              return true;
            } else {
              return false;
            }
          }

          @Override
          public String toString() {
            String circleString = "\tCircle 1 has a radius of: " + getRadius();

            return circleString;
          }
        }; // This completes the c1 object declaration + override/redefine statement.

    Circle spot2 = new Circle(4);

    System.out.print("Part 1:\n");
    System.out.println("Circle radius: " + spot1.getRadius());
    System.out.println("Circle circumference: " + spot2.getCircumference());

    System.out.println("\nPart 2: Overloaded Constructor is finished building\n");

    System.out.println("Part 3: ");
    spot2.displayAreaFormula();

    System.out.println("\n\nPart 4:");

    if (spot1.equals(spot2)) {
      System.out.println("\tObjects are equal.");
    } else {
      System.out.println("\tObjects are not equal.");
    }

    System.out.println("\n" + spot1);
    System.out.println(spot2);

    scanner.close();
  }
}

/*
 * Screen Dump
 *
 *
 * Test Case 1: Successful output - Two circles with radii 3 and 4
 *
 * Part 1: Circle radius: 3.0 Circle circumference: 25.132741228718345
 *
 * Part 2: Overloaded Constructor is finished building
 *
 * Part 3: The formula for the area of a circle is a=Pi*r*r
 *
 * Part 4: Objects are not equal.
 *
 * Circle 1 has a radius of: 3.0 Circle 2 has radius 4.0
 *
 *
 */
