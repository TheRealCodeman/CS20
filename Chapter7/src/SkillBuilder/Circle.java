/**
 * Circle class.
 */

package SkillBuilder;

import java.util.Scanner;

public class Circle {
	
	Scanner scanner = new Scanner(System.in);

	// GET RID OF 3.14 constant and replace it with Math module/class in original
	// file.
	static final double PI = Math.PI;
	static double radius;

	//constructor pre: none post: A Circle object created. Radius initialized to 1.
	public Circle() {
		radius = 1; // default radius
	}

	//PART 2 method (only this one is Part 2 and nothing else)
	public Circle(double getRadius) {
		radius = getRadius;
	}

	//Changes the radius of the circle. pre: none post: Radius has been changed.
	public void setRadius(double newRadius) {
		radius = newRadius;
	}

	/* Calculates the area of the circle. pre: none post: The area of the circle has
	 * been returned. */
	public double area() {
		double circleArea;
		circleArea = PI * radius * radius;
		return (circleArea);
	}
	
	//PART 3 Method
	public void displayAreaFormula() 
    { 
    	System.out.print("The formula for the area of a circle is a=Pi*r*r"); 
    }
	
	//PART 4 METHODS START
	public boolean equals(Object c) {
        Circle testObj = (Circle) c;

        if (testObj.getRadius() == radius) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Returns a String that represents the Circle object.
     * 
     * pre:  none
     * post: A string representing the Circle object has been returned.
     */
    public String toString() {
        String circleString = "\tCircle 2 has radius " + radius;
        
        return circleString;
    }
    //PART 4 METHODS END

	/**
	 * Returns the radius of the circle. pre: none post: The radius of the circle
	 * has been returned.
	 */
	public double getRadius() {
		return radius;
	}

	public double getCircumference() {
		double circumference = PI * 2 * radius;
		return circumference;
	}
    	
}

