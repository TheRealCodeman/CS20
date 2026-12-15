package SkillBuilder;

import java.util.Scanner;

public class CountLetters
{
	private static Scanner scanner = new Scanner(System.in);
	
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

			} 
			catch (java.util.InputMismatchException e) {
				System.out.println("You cannot enter non-integers. Try again!\n");

				scanner.nextLine(); // Clears invalid input from the scanner buffer.
			}
		}
	}
	
  public static void main(String[] args)
  {
    final int LOW = 'A'; // smallest possible value
    final int HIGH = 'Z'; // highest possible value
    int[] letterCounts = new int[HIGH - LOW + 1];
    
    String text;
    char[] textLetters;
    int offset; // array index

    /* prompt user for a text */
    text = getValidToken("Enter a text: ", 0, Integer.MAX_VALUE);

    /* convert text to char array and count letter occurrences */
    text = text.toUpperCase();
    textLetters = text.toCharArray();
    for (int letter = 0; letter < textLetters.length; letter++)
    {
      offset = textLetters[letter] - LOW;
      letterCounts[offset] = (textLetters[letter] >= LOW && offset <= HIGH) ? letterCounts[offset] + 1 : null;
    }

    /* show letter occurrences */
    for (int i = LOW; i <= HIGH; i++)
    {
      System.out.println((char) i + ": " + letterCounts[i - LOW]);
    }
  }
}
