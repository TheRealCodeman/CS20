/*

Program: Circle.java          Last Date of this Revision: December 4, 2026

Purpose: A class that models a circle and can report its radius, area, circumference and area
         formula, and compare itself with another circle.

IPO:
    Input:   A radius passed to the constructor or to setRadius() (defaults to 1).

    Process: Store the radius in a private instance variable so every Circle object keeps its own
             value, then calculate the area (PI * r * r) and circumference (2 * PI * r) on
             request.

    Output:  The radius, area, circumference, the area formula, whether two circles are equal,
             and a text description of the circle.

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE3120 Object-Oriented Programming 1

*/

package SkillBuilder;

/** Circle class. */
public class Circle {

  // Math.PI replaces the 3.14 constant from the original file because it is far more precise.
  static final double PI = Math.PI;

  /*
   * Instance variable (not static) so each Circle object keeps its own radius; private so it can
   * only be changed through the class's methods. When this was static, every Circle shared one
   * radius, so a circle created with radius 3 reported the radius of the last circle created.
   */
  private double radius;

  /**
   * Constructor.
   *
   * <p>pre: none
   *
   * <p>post: A Circle object created. Radius initialized to 1.
   */
  public Circle() {
    radius = 1; // default radius
  }

  /**
   * PART 2 method (only this one is Part 2 and nothing else). Overloaded constructor that sets the
   * radius when the object is created.
   *
   * <p>pre: none
   *
   * <p>post: A Circle object created with the given radius.
   */
  public Circle(double getRadius) {
    radius = getRadius;
  }

  /**
   * Changes the radius of the circle.
   *
   * <p>pre: none
   *
   * <p>post: Radius has been changed.
   */
  public void setRadius(double newRadius) {
    radius = newRadius;
  }

  /**
   * Calculates the area of the circle.
   *
   * <p>pre: none
   *
   * <p>post: The area of the circle has been returned.
   */
  public double area() {
    double circleArea;
    circleArea = PI * radius * radius;
    return (circleArea);
  }

  /** PART 3 Method. Displays the formula used to calculate the area of a circle. */
  public void displayAreaFormula() {
    System.out.print("The formula for the area of a circle is a=Pi*r*r");
  }

  // PART 4 METHODS START

  /**
   * Compares this circle with another object. Two circles are equal when their radii are the same.
   *
   * <p>pre: c is a Circle.
   *
   * <p>post: true has been returned if the radii match, false otherwise.
   */
  @Override
  public boolean equals(Object c) {
    Circle testObj = (Circle) c;

    if (testObj.getRadius() == radius) {
      return true;
    } else {
      return false;
    }
  }

  /*
   * Java requires objects that are equal to return the same hash code, so hashCode() is
   * overridden together with equals() and built from the same field (the radius).
   */
  @Override
  public int hashCode() {
    return Double.hashCode(radius);
  }

  /**
   * Returns a String that represents the Circle object.
   *
   * <p>pre: none
   *
   * <p>post: A string representing the Circle object has been returned.
   */
  @Override
  public String toString() {
    String circleString = "\tCircle 2 has radius " + radius;

    return circleString;
  }

  // PART 4 METHODS END

  /**
   * Returns the radius of the circle.
   *
   * <p>pre: none
   *
   * <p>post: The radius of the circle has been returned.
   */
  public double getRadius() {
    return radius;
  }

  /**
   * Calculates the circumference of the circle (2 * PI * r).
   *
   * <p>pre: none
   *
   * <p>post: The circumference of the circle has been returned.
   */
  public double getCircumference() {
    double circumference = PI * 2 * radius;
    return circumference;
  }
}
