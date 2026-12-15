package SkillBuilder;

import java.util.Scanner;

public class StudentRoster {

	static Scanner scanner = new Scanner(System.in);
	
	private static int getValidInt(String prompt, int min, int max) {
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
	
	private static String getValidToken(String prompt, int min, int max) {
		while (true) {
			System.out.print(prompt);

			try {
				String value = scanner.next();

				if (value.length() >= min && value.length() <= max) {
					return value;
				}

				System.out.println("That was longer than acceptable.");

				System.out.println("Please enter a number between " + min + " and " + max + ".\n");

			} catch (java.util.InputMismatchException e) {
				System.out.println("You cannot enter non-integers. Try again!\n");

				scanner.nextLine(); // Clears invalid input from the scanner buffer.
			}
		}
	}
	
    public static void main(String[] args) 
    {
        int studentCount = getValidInt("How many students are in your class?\n", 1, Integer.MAX_VALUE);
        String[] studentNames = new String [studentCount];
        for (int i = 0; i <= studentCount - 1; i++)
        {
        	scanner.nextLine();
            int studentNumber = i + 1;
            String studentName = getValidToken("\nWhat is student " + studentNumber + "'s name?\n", 1, Integer.MAX_VALUE);
            studentNames[i] = studentName;
        }
        System.out.println("\nStudent Roster:");
        for (int i = 0; i < studentCount - 1; i++)
        {
        	System.out.println("\t" + studentNames[i]);
        }
        scanner.close();
    }   
}