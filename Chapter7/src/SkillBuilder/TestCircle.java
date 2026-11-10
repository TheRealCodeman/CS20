package SkillBuilder;

public class TestCircle {

	public static void main(String[] args) {
	      //Copy and paste appropriate parts of this main method back to original file to add part 3:
	    	Circle spot1 = new Circle(3)
	    	{
	    		@Override
	    		public boolean equals(Object c) 
	    		{
	    			Circle testObj = (Circle) c;

	    	        if (testObj.getRadius() == radius) {
	    	            return false;
	    	        } else {
	    	            return true;
	    	        }
	    		}
	    		
	    		@Override
	    		public String toString() {
	    	        String circleString = "Circle has a radius of: " + radius;
	    	        
	    	        return circleString;
	    	    }
	    		
	    	}; //This completes the c1 object declaration + override/redefine statement.
	        
	    	Circle spot2 = new Circle(4);
	    	
	    	System.out.print("Part 1:\n");
	        System.out.println("Circle radius: " + spot1.getRadius());
	        System.out.println("Circle circumference: " + spot2.getCircumference());
	        
	        System.out.println("\nPart 2: Overloaded Constructor is finished building\n");
	        
	        System.out.println("Part 3: ");
	        Circle.displayAreaFormula();
	        
	        System.out.println("\n\nPart 4: I feel like today's opposite day so the results of whether the radii match\nor not is opposite to the truth;\nthis was done for the sole purpose of overriding the the equals and toString methods:\n");

	    	if (spot1.equals(spot2)) {
	    	    System.out.println("\nObjects are equal.");
	    	} else {
	    	    System.out.println("Objects are not equal.");
	    	}

	    	System.out.println(spot1);
	    	System.out.println(spot2);
	    }

}
