/*

Program: TestGameOf21.java          Last Date of this Revision: December 4, 2026

Purpose: An application that creates a GameOf21 object and starts the game through its main menu.

IPO:
 Input:   Integer menu selections (0-2) and gameplay selections (1-2), including possible invalid
          numbers or non-integer entries.

 Process: Create a GameOf21 object, call its runGameOf21() method, validate menu and gameplay
          selections, execute the selected game operations, and repeat the menu until the user
          chooses to quit.

 Output:  The game menu, rules, dealt cards, gameplay results, input-validation messages, and
          goodbye message.

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE3120 Object-Oriented Programming 1

*/

package Mastery;

/** Starts the game of 21 by creating a GameOf21 object and running its menu. */
public class TestGameOf21 {

  public static void main(String[] args) {
    GameOf21 blackJack = new GameOf21();
    blackJack.runGameOf21();
  }

}

/*
 * Screen Dump
 *
 *
 * Test Case 1: Successful output — Quit game
 *
 * Navigate using number keys then enter: 0. Quit 1. Start a new round 2. Rules
 * of the game 0 Goodbye!
 *
 *
 * Test Case 2: Successful output — Display rules
 *
 * Navigate using number keys then enter: 0. Quit 1. Start a new round 2. Rules
 * of the game 2
 *
 * Here are the rules: You are dealt two cards and can choose to hit or stay.
 * Each card can be Ace through King. Ace cards are worth 11 by default. If
 * keeping an Ace at 11 results in a total above 21, its value drops to 1. Jack,
 * Queen, and King are worth 10. Having 21 in your hand is an instant win.
 * Having above 21 in your hand is a bust. The goal is to get closer to 21 than
 * the AI without going over. The AI draws until it reaches at least 17.
 *
 * Navigate using number keys then enter: 0. Quit 1. Start a new round 2. Rules
 * of the game 0 Goodbye!
 *
 *
 * Test Case 3: Successful output — Player chooses to stay
 *
 * Navigate using number keys then enter: 0. Quit 1. Start a new round 2. Rules
 * of the game 1
 *
 * Your cards: [8, 7] AI's first card: 10
 *
 * Choose your action: 1. Stay 2. Hit 1
 *
 * AI's turn...
 *
 * Your final cards: [8, 7] AI's cards: [10, 6, 2]
 *
 * Your total: 15 AI total: 18 AI wins!
 *
 * Navigate using number keys then enter: 0. Quit 1. Start a new round 2. Rules
 * of the game 0 Goodbye!
 *
 *
 * Test Case 4: Successful output — Player hits and reaches 21
 *
 * Navigate using number keys then enter: 0. Quit 1. Start a new round 2. Rules
 * of the game 1
 *
 * Your cards: [7, 4] AI's first card: 9
 *
 * Choose your action: 1. Stay 2. Hit 2 Your cards: [7, 4, 10] Your current
 * total is: 21 You reached 21! You win!
 *
 *
 * Test Case 5: Boundary held — Player reaches exactly 21
 *
 * Navigate using number keys then enter: 0. Quit 1. Start a new round 2. Rules
 * of the game 1
 *
 * Your cards: [10, 6] AI's first card: 8
 *
 * Choose your action: 1. Stay 2. Hit 2 Your cards: [10, 6, 5] Your current
 * total is: 21 You reached 21! You win!
 *
 *
 * Test Case 6: Boundary broken — Player exceeds 21
 *
 * Navigate using number keys then enter: 0. Quit 1. Start a new round 2. Rules
 * of the game 1
 *
 * Your cards: [10, 8] AI's first card: 7
 *
 * Choose your action: 1. Stay 2. Hit 2 Your cards: [10, 8, 6] You busted with
 * 24! AI wins with 17!
 *
 *
 * Test Case 7: Illogical input — Negative numbers, letters, zero and invalid
 * choices
 *
 * Navigate using number keys then enter: 0. Quit 1. Start a new round 2. Rules
 * of the game -1 That number wasn't mapped to anything. Please enter a number
 * between 0 and 2.
 *
 * abc You cannot enter non-integers. Try again!
 *
 * 3 That number wasn't mapped to anything. Please enter a number between 0 and
 * 2.
 *
 * 1
 *
 * Your cards: [8, 5] AI's first card: 9
 *
 * Choose your action: 1. Stay 2. Hit 0 That number wasn't mapped to anything.
 * Please enter a number between 1 and 2.
 *
 * abc You cannot enter non-integers. Try again!
 *
 * 3 That number wasn't mapped to anything. Please enter a number between 1 and
 * 2.
 *
 * 1
 *
 * AI's turn...
 *
 * Your final cards: [8, 5] AI's cards: [9, 7, 3]
 *
 * Your total: 13 AI total: 19 AI wins!
 *
 *
 * Test Case 8: Successful output — Ace changes from 11 to 1
 *
 * Navigate using number keys then enter: 0. Quit 1. Start a new round 2. Rules
 * of the game 1
 *
 * Your cards: [Ace, 8] AI's first card: 6
 *
 * Choose your action: 1. Stay 2. Hit 2 Your cards: [Ace, 8, 7] Your current
 * total is: 16
 *
 *
 * Test Case 9: Successful output — AI busts
 *
 * Navigate using number keys then enter: 0. Quit 1. Start a new round 2. Rules
 * of the game 1
 *
 * Your cards: [10, 9] AI's first card: 10
 *
 * Choose your action: 1. Stay 2. Hit 1
 *
 * AI's turn...
 *
 * Your final cards: [10, 9] AI's cards: [10, 8, 5]
 *
 * Your total: 19 AI total: 23 AI busted! You win!
 *
 *
 * Test Case 10: Successful output — Natural 21
 *
 * Navigate using number keys then enter: 0. Quit 1. Start a new round 2. Rules
 * of the game 1
 *
 * Your cards: [Ace, King] AI's first card: 7
 *
 * Your final cards: [Ace, King] AI's cards: [7, 8] You win with 21!
 *
 *
 * Test Case 11: Successful output — Both sides receive 21
 *
 * Navigate using number keys then enter: 0. Quit 1. Start a new round 2. Rules
 * of the game 1
 *
 * Your cards: [Ace, King] AI's first card: Ace
 *
 * Your final cards: [Ace, King] AI's cards: [Ace, King] Both sides have 21!
 * It's a tie!
 *
 *
 */
