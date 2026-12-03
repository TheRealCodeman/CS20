package SkillBuilder;

public class TestRectangle {

	public static void main(String args[]) {
		// Create default rect2 first (2.00 x 2.00) with overridden equals and toString
		Rectangle rect2 = new Rectangle() {
			@Override
			public boolean equals(Object c) {
				if (!(c instanceof Rectangle)) {
					return false;
				}
				Rectangle testObj = (Rectangle) c;

				if (testObj.length == length && testObj.width == width) {
					return true;
				} else {
					return false;
				}
			}

			@Override
			public String toString() {
				double perimeter = 2 * (width + length);
				String rectString = "Bot perimeter: " + perimeter;

				return rectString;
			}
		};

		// Use rect2 to validate user input before constructing rect1
		double input1 = rect2.getValidInt("Part 1:\nEnter a length:\n", 1, Integer.MAX_VALUE);
		double input2 = rect2.getValidInt("Enter a width:", 1, Integer.MAX_VALUE);

		// Part 3 done with overriding to correct version on rect1
		Rectangle rect1 = new Rectangle(input1, input2) {
			@Override
			public boolean equals(Object c) {
				if (!(c instanceof Rectangle)) {
					return false;
				}
				Rectangle testObj = (Rectangle) c;

				if (testObj.length == length && testObj.width == width) {
					return true;
				} else {
					return false;
				}
			}

			@Override
			public String toString() {
				double perimeter = 2 * (width + length);
				String rectString = "Perimeter: " + perimeter;

				return rectString;
			}
		};

		System.out.println("\nYour area is: " + rect1.findArea() + "\nYour perimeter: " + rect1.findPerimeter());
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
