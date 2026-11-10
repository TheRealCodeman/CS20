/*

Program: MySavings.java          Last Date of this Revision: Nov 4, 2026

Purpose: An application that stores money using a digital piggy‑bank

IPO:
    Input:   Keyboard numbers (as dollars & navigation), enter key
    Process: (validate input, otherwise re‑prompt), then (depending on if it was navigation
              or money) add or subtract from piggy‑bank object or return the number‑key
              corresponds to according to navigation methods (e.g., adding to piggy‑bank –
              nickel, dime, etc., removing from piggy‑bank, showing total, exit program)
    Output:  Options on what to add (1. for nickel, 2 for dimes, etc, etc), total after
              adding or subtracting from piggy‑bank, message asking how much money user
              wants taken from bank, just total of money from piggy‑bank or goodbye message

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE3120 Second Language Programming 1

*/

package Mastery;

import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Simple console‑based “digital piggy‑bank”.
 */
public final class MySavings {

  /** The live‑tracked total of money in this instance. */
  private double total;

  /** Coin values. */
  private static final double NICKEL = 0.05;
  private static final double DIME = 0.10;
  private static final double QUARTER = 0.25;

  /** Runs the interactive menu. */
  private void runPiggyBank() {
	    try (Scanner scanner = new Scanner(System.in)) {
	      int choice = promptChoice(scanner);
	
	      switch (choice) {
	        case 1:
	          System.out.println("You are not American; you are Canadian.");
	          break;
	
	        case 2:
	          System.out.print("Enter amount of nickels wanted: ");
	          int nickelCount = scanner.nextInt();
	          total += nickelCount * NICKEL;
	          break;
	
	        case 3:
	          System.out.print("Enter amount of dimes wanted: ");
	          int dimeCount = scanner.nextInt();
	          total += dimeCount * DIME;
	          break;
	
	        case 4:
	          System.out.print("Enter amount of quarters wanted: ");
	          int quarterCount = scanner.nextInt();
	          total += quarterCount * QUARTER;
	          break;
	
	        case 5:
	          System.out.println("Total: $"
	              + BigDecimal.valueOf(total).stripTrailingZeros());
	          break;
	
	        case 6:
	          System.out.print(
	              "Enter amount of money to take out of the bank (must be a multiple of 0.05): ");
	          double withdrawal = scanner.nextDouble();
	          total -= withdrawal;
	          break;
	
	        default:
	          // This should never happen because input is validated.
	          throw new IllegalStateException("Unexpected menu choice: " + choice);
      }
    }
  }

  /**
   * Prompts the user until a valid menu choice (0‑6) is entered.
   *
   * @param scanner the {@link Scanner} used for input
   * @return a valid menu option
   */
  private static int promptChoice(Scanner scanner) {
    System.out.print(
        "Navigate using number keys then enter:\n"
            + "0. Quit\n"
        	+ "1. Add a penny\n"
            + "2. Add a nickel\n"
            + "3. Add a dime\n"
            + "4. Add a quarter\n"
            + "5. Show total\n"
            + "6. Take money out of bank\n"
            + "\nEnter a choice: ");

    while (true) {
      try {
        int value = scanner.nextInt();
        if (value >= 0 && value <= 6) {
          return value;
        }
        System.out.print("You did not select a functioning number key. Try again: ");
      } catch (InputMismatchException e) {
        System.out.print("You cannot enter symbols that do not match the context. Try again: ");
        scanner.nextLine(); // discard invalid input
      }
    }
  }

  // Main console process:
  public static void main(String[] args) {
    MySavings piggyBank = new MySavings();
    piggyBank.runPiggyBank();

    
    try (Scanner scanner = new Scanner(System.in))
    {
    	System.out.print("\nThis process has concluded.\nWould you like to start another?\nType 1 for yes or 2 for no: ");
    	int exitInt = scanner.nextInt();
    	if (exitInt == 1) 
    	{
    		System.exit(0);
    	}
    	
    	else if (exitInt == 2) 
    	{
    		System.out.println("Starting new process...\n\n");
    		piggyBank.runPiggyBank();
    	}
    }
    
    catch (Exception e)
    {
    	System.out.print("You triggered an error saying: " + e);
    }
  }
}

/* Screen Dump

Test Case 1: Successful output:


 */