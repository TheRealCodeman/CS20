/*

Program: MySavings.java          Last Date of this Revision: December 4, 2026

Purpose: An application that simulates a digital piggy-bank, allowing users to add nickels, dimes,
         and quarters, view their savings, and withdraw selected coins.

IPO:
    Input:   Integer menu selections (0-6), coin quantities (non-negative integers), and a coin
             selection (1-3) when withdrawing. Reject non-integer quantities and menu numbers
             outside their permitted ranges, then re-prompt.

    Process: Display the piggy-bank menu, validate menu selections and coin quantities, add the
             selected quantities of nickels, dimes, or quarters to the piggy-bank, calculate the
             total monetary value of stored coins, display coin counts and savings, process
             withdrawal selections (never allowing more coins out than are stored), and repeat the
             menu until the user chooses to quit.

    Output:  Menu options for adding coins, viewing savings, withdrawing coins, and quitting;
             messages explaining that pennies are unavailable; updated coin totals and monetary
             balances; withdrawal confirmations; input-validation messages; and a goodbye message.

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE3120 Object-Oriented Programming 1

*/

package Mastery;

import java.util.InputMismatchException;
import java.util.Scanner;

/** Simple console-based "digital piggy-bank". */
public final class MySavings {

  /*
   * The live-tracked total of money in this instance. The counts are private so that only this
   * object's own menu operations can change them, which is what stops a withdrawal from taking
   * the balance below zero.
   */
  private int nickelCount = 0;
  private int dimeCount = 0;
  private int quarterCount = 0;

  /** Coin values. */
  private static final double NICKEL = 0.05;
  private static final double DIME = 0.10;
  private static final double QUARTER = 0.25;

  private Scanner scanner = new Scanner(System.in);

  /*
   * This debugs all faulty inputs by call and with appropriate arguments plugged to avoid
   * repetitive loop-containing try-catch blocks. Also prompts the user until a valid integer
   * within [min, max] is entered.
   *
   * The range is a parameter so the same method can check menu choices (0-6), coin selections
   * (1-3), deposits (0 and up) and withdrawals (0 up to the coins currently stored).
   */
  private final int getValidInt(String prompt, int min, int max) {
    while (true) {
      System.out.print(prompt);
      try {
        int value = scanner.nextInt();

        if (value >= min && value <= max) {
          return value;
        } else {
          System.out.println("That number wasn't mapped to anything.");
        }

        System.out.println("Please enter a number between " + min + " and " + max + ".\n");

      } catch (InputMismatchException e) {
        System.out.println("Error: " + e + "\nYou cannot enter non-integers. Try again!\n");
        scanner.nextLine(); // Clear invalid input from scanner buffer
      }
    }
  }

  /** Runs the interactive menu. */
  void runPiggyBank() {

    while (true) {

      int choice =
          getValidInt(
              "Navigate using number keys then enter:\n"
                  + "0. Quit\n"
                  + "1. Add a penny\n"
                  + "2. Add a nickel\n"
                  + "3. Add a dime\n"
                  + "4. Add a quarter\n"
                  + "5. Show total\n"
                  + "6. Take money out of bank\n"
                  + "\nEnter a choice: ",
              0,
              6);

      switch (choice) {
        case 0:
          System.out.print("Goodbye!");
          System.exit(0);
          break;

        case 1:
          System.out.println("Pennies are decommisioned in Canada.\n");
          break;

        /*
         * Deposits: the local variable holds how many coins the user is adding, and this.xCount
         * is the piggy-bank's stored total for that coin.
         */
        case 2:
          int nickelCount = getValidInt("Enter amount of nickels wanted: ", 0, Integer.MAX_VALUE);
          this.nickelCount += nickelCount;
          break;

        case 3:
          int dimeCount = getValidInt("Enter amount of dimes wanted: ", 0, Integer.MAX_VALUE);
          this.dimeCount += dimeCount;
          break;

        case 4:
          int quarterCount =
              getValidInt("Enter amount of quarters wanted: ", 0, Integer.MAX_VALUE);
          this.quarterCount += quarterCount;
          break;

        case 5:
          double total =
              NICKEL * this.nickelCount
                  + DIME * this.dimeCount
                  + QUARTER * this.quarterCount;

          // %.2f rounds to cents, so a floating-point result such as 0.30000000000000004
          // prints as 0.30.
          System.out.println(
              "Total: $"
                  + String.format("%.2f", total)
                  + "\nNickels: "
                  + this.nickelCount
                  + "\nDimes: "
                  + this.dimeCount
                  + "\nQuarters: "
                  + this.quarterCount);
          break;

        case 6:
          // The coin selection goes through getValidInt() so letters and numbers outside 1-3
          // are rejected and re-prompted instead of crashing or being silently ignored.
          int coinType =
              getValidInt(
                  "Enter a number from the list representing"
                      + " the type of coin you want to take out: \n"
                      + "    1. Nickels\n"
                      + "    2. Dimes\n"
                      + "    3. Quarters\n\n",
                  1,
                  3);

          /*
           * Each withdrawal's upper limit is the number of that coin currently stored, so the
           * user can take out anything from 0 up to everything they have, but never more.
           */
          switch (coinType) {
            case 1:
              nickelCount =
                  getValidInt(
                      "\n\nEnter how many nickels you want to withdraw: ", 0, this.nickelCount);
              this.nickelCount -= nickelCount;
              System.out.println("Withdrawn!");
              break;

            case 2:
              dimeCount =
                  getValidInt("\n\nEnter how many dimes you want to withdraw: ", 0, this.dimeCount);
              this.dimeCount -= dimeCount;
              System.out.println("Withdrawn!");
              break;

            case 3:
              quarterCount =
                  getValidInt(
                      "\n\nEnter how many quarters you want to withdraw: ", 0, this.quarterCount);
              this.quarterCount -= quarterCount;
              System.out.println("Withdrawn!");
              break;

            default:
              // getValidInt() only returns 1-3 here, so no other coin type can reach this point.
              break;
          }

          break;

        default:
          // getValidInt() only returns 0-6 here, so no other menu choice can reach this point.
          break;
      }
    }
  }
}
