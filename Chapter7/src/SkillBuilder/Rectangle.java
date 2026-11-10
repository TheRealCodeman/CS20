/* COPY & PASTE APPROPRIATE PARTS OF circle class, convert then unify 
to finish all parts 1-3 for Skillbuilders */
package SkillBuilder;

public class Rectangle {
	/**
	 * constructor 
	 * pre: none 
	 * post: A Rectangle object created. Both 2 dimensions initialized to 2.
	 */
	double length;
	double width;
	
	public void Rectangle (double getLength, double getWidth) 
	{
		length = getLength;
		width = getWidth;
	}
	
	public void Rectangle()
	{
		length = 2.00;
		width = 2.00;
	}

	/**
	 * Changes the radius of the circle. 
	 * pre: none 
	 * post: Radius has been changed.
	 */
	public double findArea() 
	{
		return length * width;
	}
	
	/**  * Displays the formula for the area of a circle. 
	 * * pre: none * post: The formula for area of a circle has been displayed. */ 
	public static void displayAreaFormula() 
	{ 
		System.out.println("The formula for the area of a rectangle is a=W*H"); 
	}
	
		//PART 3 METHODS START
		public boolean equals(Object c) {
	        Rectangle testObj = (Rectangle) c;

	        if (testObj.length == length| testObj.width == width) {
	            return false; //This is intentionally faulty to work with a successful solution when it is overridden
	        } else {
	            return true; 
	        }
	    }

	    /**
	     * Returns a String that represents the Circle object.
	     * 
	     * pre:  none
	     * post: A string representing the Circle object has been returned.
	     */
	    public String toString() {
	        double perimeter = 2 * width + 2 * length;
	    	String rectString = "Perimeter: " + perimeter;
	        
	        return rectString;
	    }
	    //PART 3 METHODS END
	
	/**
	 * Calculates the area of the circle. 
	 * pre: none 
	 * post: The area of the circle has been returned.
	 */
	public double findPerimeter() 
	{
		return (2 * length) + (2 * width);
	}


}

