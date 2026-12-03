package SkillBuilder;

import java.util.Scanner;

public class TestRectangle {

	public static void main (String args[]) 
	{
		Scanner scanner = new Scanner(System.in);
		
		//Part 3 done with overriding to correct version
		Rectangle rect1 = new Rectangle()
    	{
    		@Override
    		public boolean equals(Object c) 
    		{
    			Rectangle testObj = (Rectangle) c;

    	        if (testObj.length == length| testObj.width == width) {
    	            return true;
    	        } else {
    	            return false;
    	        }
    		}
    		
    		@Override
    		public String toString() {
    	        String rectangleString = "The rectangle has a length of: " + length + "\nThe width is also: " + width;
    	        
    	        return rectangleString;
    	    }
    		
    	}; /* This completes the c1 object declaration + override/redefine statement. 
    		* Also these work without needing a foreign class that extends or implements
    	 	* because both are defined in java.lang.Object, a resource of the compiler.*/
		
		System.out.print("Part 1:\nEnter a length:\n");
		double input1 = scanner.nextDouble();

		System.out.println("Enter a width:");
		double input2 = scanner.nextDouble();
		rect1.Rectangle(input1, input2);
		
		Rectangle rect2 = new Rectangle();
		
		System.out.println("\nYour area is: " + rect1.findArea() + "\nYour perimeter: " + rect1.findPerimeter());
		System.out.println("\nPart 2: "); 
		Rectangle.displayAreaFormula();
		
		System.out.println("\nPart 3:");
		if (rect1.equals(rect2)) {
    	    System.out.println("\nObjects are equal.");
    	} else {
    	    System.out.println("Objects are not equal.");
    	}

    	System.out.println(rect1);
    	System.out.println(rect2);
		
		
		scanner.close();
		
	}
}
