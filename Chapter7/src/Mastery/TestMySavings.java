/*

Program: TestMySavings.java          Last Date of this Revision: December 4, 2026

Purpose: An application that creates a MySavings object and launches the digital piggy-bank menu
         through its runPiggyBank() method.

IPO:
    Input:   Integer menu selections (0-6), coin quantities, and withdrawal coin selections (1-3),
             including invalid numbers and non-integer entries.

    Process: Create a MySavings object, call its runPiggyBank() method, allow the user to navigate
             the piggy-bank menu, add or withdraw coins, display savings, validate menu selections
             and coin quantities, and repeat the menu until the user chooses to quit.

    Output:  Piggy-bank menu options, coin quantities, updated savings totals, withdrawal
             confirmations, input-validation messages, unavailable-penny notifications, and a
             goodbye message.

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE3120 Object-Oriented Programming 1

*/

package Mastery;

/** Starts the digital piggy-bank by creating a MySavings object and running its menu. */
public class TestMySavings {

  // Main console process:
  public static void main(String[] args) {

    MySavings piggyBank = new MySavings();
    piggyBank.runPiggyBank();
  }

}

/*
 * Screen Dump
 *
 *
 * Test Case 1: Successful output - Add coins and display total
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 2 Enter amount of nickels wanted: 10
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 3 Enter amount of dimes wanted: 5
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 4 Enter amount of quarters wanted: 4
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 5 Total: $2.00 Nickels: 10 Dimes: 5 Quarters: 4
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 0 Goodbye!
 *
 *
 * Test Case 2: Successful output - Attempt to add pennies
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 1 Pennies are decommisioned in Canada.
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 0 Goodbye!
 *
 *
 * Test Case 3: Boundary held - Zero coins added
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 2 Enter amount of nickels wanted: 0
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 5 Total: $0.00 Nickels: 0 Dimes: 0 Quarters: 0
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 0 Goodbye!
 *
 *
 * Test Case 4: Illogical input - Negative number, letters, and valid quantity
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 2 Enter amount of nickels wanted: -1 That number wasn't
 * mapped to anything. Please enter a number between 0 and 2147483647.
 *
 * abc Error: java.util.InputMismatchException You cannot enter non-integers.
 * Try again!
 *
 * 5
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 5 Total: $0.25 Nickels: 5 Dimes: 0 Quarters: 0
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 0 Goodbye!
 *
 *
 * Test Case 5: Successful output - Withdraw nickels
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 2 Enter amount of nickels wanted: 4
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 6 Enter a number from the list representing the type of coin
 * you want to take out: 1. Nickels 2. Dimes 3. Quarters
 *
 * 1
 *
 * Enter how many nickels you want to withdraw: 2 Withdrawn!
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 5 Total: $0.10 Nickels: 2 Dimes: 0 Quarters: 0
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 0 Goodbye!
 *
 *
 * Test Case 6: Successful output - Withdraw dimes
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 2 Enter amount of nickels wanted: 4
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 3 Enter amount of dimes wanted: 3
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 6 Enter a number from the list representing the type of coin
 * you want to take out: 1. Nickels 2. Dimes 3. Quarters
 *
 * 2
 *
 * Enter how many dimes you want to withdraw: 1 Withdrawn!
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 5 Total: $0.40 Nickels: 4 Dimes: 2 Quarters: 0
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 0 Goodbye!
 *
 *
 * Test Case 7: Illogical input - Invalid menu selections
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: -1 That number wasn't mapped to anything. Please enter a
 * number between 0 and 6.
 *
 * abc Error: java.util.InputMismatchException You cannot enter non-integers.
 * Try again!
 *
 * 7 That number wasn't mapped to anything. Please enter a number between 0 and
 * 6.
 *
 * 5 Total: $0.00 Nickels: 0 Dimes: 0 Quarters: 0
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 0 Goodbye!
 *
 *
 * Test Case 8: Invalid withdrawal selection - Unmapped coin type
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 6 Enter a number from the list representing the type of coin
 * you want to take out: 1. Nickels 2. Dimes 3. Quarters
 *
 * 4 That number wasn't mapped to anything. Please enter a number between 1
 * and 3.
 *
 * Enter a number from the list representing the type of coin you want to take
 * out: 1. Nickels 2. Dimes 3. Quarters
 *
 * 1
 *
 * Enter how many nickels you want to withdraw: 0 Withdrawn!
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 0 Goodbye!
 *
 *
 * Test Case 9: Boundary broken - Withdraw more coins than are stored
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 2 Enter amount of nickels wanted: 5
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 6 Enter a number from the list representing the type of coin
 * you want to take out: 1. Nickels 2. Dimes 3. Quarters
 *
 * 1
 *
 * Enter how many nickels you want to withdraw: 8 That number wasn't mapped
 * to anything. Please enter a number between 0 and 5.
 *
 * Enter how many nickels you want to withdraw: 5 Withdrawn!
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 5 Total: $0.00 Nickels: 0 Dimes: 0 Quarters: 0
 *
 * Navigate using number keys then enter: 0. Quit 1. Add a penny 2. Add a nickel
 * 3. Add a dime 4. Add a quarter 5. Show total 6. Take money out of bank
 *
 * Enter a choice: 0 Goodbye!
 *
 *
 */
