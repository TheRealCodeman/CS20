/*

Program: GameOf21.java          Last Date of this Revision: December 4, 2026

Purpose: An application that allows a player to play a game of 21 against an AI opponent using
         randomly generated playing cards and a menu-driven interface.

IPO:
 Input:   Integer menu selections (0-2) and gameplay selections (1-2). Reject non-integers and
          numbers outside the permitted ranges, then re-prompt.

 Process: Display the game menu and rules when requested, create a Player object for the user and
          one for the AI, deal each two random PlayerCard objects, calculate hand totals while
          adjusting Aces between 11 and 1, allow the player to hit or stay, have the AI draw until
          reaching at least 17, and determine the winner by comparing final hand totals while
          accounting for busts, natural 21s, and ties.

 Output:  Game instructions, dealt cards, current and final hand totals, input-validation
          messages, bust notifications, round results (player win, AI win, or tie), and a goodbye
          message when quitting.

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE3120 Object-Oriented Programming 1

*/

package Mastery;

// The HashMap import makes handling much more efficient than if-else-if chains
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 * The game controller (client class). GameOf21 owns the deck lookup table and the menu, deals
 * PlayerCard objects to two Player objects, and sends them messages such as addCard() and
 * calculateTotal() to run each round.
 */
public class GameOf21 {

  // Shared utilities and master card lookup table.
  private final Scanner scanner = new Scanner(System.in);
  private final Random random = new Random();
  private final HashMap<Integer, String> cardMap = new HashMap<>();

  /*
   * This constructor initializes the master card lookup table once when a GameOf21 object is
   * created. Integer keys make mapping numbers to cards and indexing easier throughout the program.
   */
  GameOf21() {
    cardMap.put(1, "Ace");
    cardMap.put(2, "2");
    cardMap.put(3, "3");
    cardMap.put(4, "4");
    cardMap.put(5, "5");
    cardMap.put(6, "6");
    cardMap.put(7, "7");
    cardMap.put(8, "8");
    cardMap.put(9, "9");
    cardMap.put(10, "10");
    cardMap.put(11, "Jack");
    cardMap.put(12, "Queen");
    cardMap.put(13, "King");
  }

  /*
   * Repeatable input-validation subprogram with recent, previous uses. Centralizes integer
   * prompts, range restrictions, and faulty-input handling to avoid repetitive loop-containing
   * try-catch blocks.
   *
   * This is has been a permanent addition to future Java programs in this project that include
   * user input starting this package.
   */
  private int getValidInt(String prompt, int min, int max) {
    while (true) {
      System.out.print(prompt);

      try {
        int value = scanner.nextInt();

        if (value >= min && value <= max) {
          return value;
        }

        System.out.println("That number wasn't mapped to anything.");

        System.out.println("Please enter a number between " + min + " and " + max + ".\n");

      } catch (InputMismatchException e) {
        System.out.println("You cannot enter non-integers. Try again!\n");

        scanner.nextLine(); // Clears invalid input from the scanner buffer.
      }
    }
  }

  /*
   * Returns the point value of a card name. Aces start at 11 (a Player lowers them to 1 when
   * needed), face cards are worth 10, and numbered cards are worth their number. This is the same
   * rule the hand total used before cards became PlayerCard objects; it now runs once, when the
   * card is dealt, so each PlayerCard already knows its value.
   */
  private int cardValue(String card) {
    if (card.equals("Ace")) {
      return 11;
    } else if (card.equals("Jack") || card.equals("Queen") || card.equals("King")) {
      return 10;
    } else {
      return cardMapValue(card);
    }
  }

  /*
   * Returns the mathematical value of a numbered card in a hand. This performs a reverse lookup
   * using the master card map. Aces and face cards are handled separately in cardValue().
   */
  private int cardMapValue(String card) {
    for (int i = 2; i <= 10; i++) {
      if (cardMap.get(i).equals(card)) {
        return i;
      }
    }

    // Generated card names should always match an existing lookup entry.
    return 0;
  }

  /*
   * Checks whether the player's hand is still within the valid playing range. Returns false when
   * the player has busted.
   */
  private boolean isPlaying(Player player) {
    int playerTotal = player.calculateTotal();

    if (playerTotal > 21) {
      System.out.println("You busted with " + playerTotal + "!");
      return false;
    }

    System.out.println("Your current total is: " + playerTotal);
    return true;
  }

  /*
   * Generates a random card using the master card lookup table. The upper bound of nextInt() is
   * exclusive, so it is cardMap.size() + 1: that makes 13 (King) reachable and keeps every mapped
   * card from Ace through King equally likely.
   */
  private PlayerCard dealCard() {
    int cardNumber = random.nextInt(1, cardMap.size() + 1);
    String name = cardMap.get(cardNumber);
    return new PlayerCard(name, cardValue(name));
  }

  /*
   * Adds a newly generated card to the supplied player's hand. The Player object stores its own
   * cards, so GameOf21 only has to send it the card.
   */
  private void addCard(Player player) {
    player.addCard(dealCard());
  }

  /*
   * Controls an entire round independently of the main menu. Maintains separate Player objects for
   * the player and AI, manages their turns, and delegates calculations to the Player objects and
   * bust checks to isPlaying().
   */
  private void playRound() {
    Player player = new Player();
    Player ai = new Player();

    // Deals two initial cards to each participant.
    addCard(player);
    addCard(player);

    addCard(ai);
    addCard(ai);

    System.out.println("\nYour cards: " + player.getCards());
    System.out.println("AI's first card: " + ai.getFirstCard());

    int playerTotal = player.calculateTotal();
    int aiTotal = ai.calculateTotal();

    /*
     * Checks for an immediate 21 after the initial deal. Neither participant needs another turn
     * if a natural 21 occurs.
     */
    if (playerTotal == 21 || aiTotal == 21) {
      System.out.println("\nYour final cards: " + player.getCards());
      System.out.println("AI's cards: " + ai.getCards());

      if (playerTotal == 21 && aiTotal == 21) {
        System.out.println("Both sides have 21! It's a tie!");
      } else if (playerTotal == 21) {
        System.out.println("You win with 21!");
      } else {
        System.out.println("AI wins with 21!");
      }

      return;
    }

    // Player's turn: repeatedly chooses whether to accept another card.
    boolean playerPlaying = true;

    while (playerPlaying) {
      int choice = getValidInt("\nChoose your action:\n" + "1. Stay\n" + "2. Hit\n", 1, 2);

      if (choice == 1) {
        break;
      }

      addCard(player);

      System.out.println("Your cards: " + player.getCards());
      playerPlaying = isPlaying(player);

      playerTotal = player.calculateTotal();

      // Reaching 21 immediately ends the round in the player's favour.
      if (playerTotal == 21) {
        System.out.println("You reached 21! You win!");
        return;
      }
    }

    playerTotal = player.calculateTotal();

    /*
     * A player bust immediately ends the round without an AI turn. The return is needed because
     * an if statement only controls its own block; without it, the method would carry on into the
     * AI's turn and the final comparison.
     */
    if (!playerPlaying) {
      System.out.println("AI wins with " + aiTotal + "!");
      return;
    }

    /*
     * AI's turn: follows a fixed strategy of drawing until reaching at least 17. The AI's total is
     * recalculated after every card.
     */
    System.out.println("\nAI's turn...");

    while (aiTotal < 17) {
      addCard(ai);
      aiTotal = ai.calculateTotal();
    }

    // Reveals both completed hands before comparing their totals.
    System.out.println("\nYour final cards: " + player.getCards());
    System.out.println("AI's cards: " + ai.getCards());

    System.out.println("\nYour total: " + playerTotal);
    System.out.println("AI total: " + aiTotal);

    // Determines the winner, accounting for a bust before comparing totals.
    if (aiTotal > 21) {
      System.out.println("AI busted! You win!");
    } else if (playerTotal > aiTotal) {
      System.out.println("You win!");
    } else if (aiTotal > playerTotal) {
      System.out.println("AI wins!");
    } else {
      System.out.println("It's a tie!");
    }
  }

  /*
   * Displays the rules independently of the round controller. Separating presentation from
   * gameplay keeps the round logic focused.
   */
  private void displayRules() {
    System.out.println(
        "\nHere are the rules:\n"
            + "You are dealt two cards and can choose to hit or stay.\n"
            + "Each card can be Ace through King.\n"
            + "Ace cards are worth 11 by default. If keeping an Ace at 11 "
            + "results in a total above 21, its value drops to 1.\n"
            + "Jack, Queen, and King are worth 10.\n"
            + "Having 21 in your hand is an instant win.\n"
            + "Having above 21 in your hand is a bust.\n"
            + "The goal is to get closer to 21 than the AI without going over.\n"
            + "The AI draws until it reaches at least 17.");
  }

  /*
   * Main game controller. Repeats menu navigation until the user chooses to quit, delegating each
   * operation to its corresponding method rather than implementing gameplay directly in the menu.
   */
  void runGameOf21() {
    boolean running = true;

    while (running) {
      int choice =
          getValidInt(
              "\nNavigate using number keys then enter:\n"
                  + "0. Quit\n"
                  + "1. Start a new round\n"
                  + "2. Rules of the game\n",
              0,
              2);

      switch (choice) {
        case 0:
          System.out.println("Goodbye!");
          running = false;
          break;

        case 1:
          playRound();
          break;

        case 2:
          displayRules();
          break;

        default:
          System.out.println("Invalid menu choice.");
          break;
      }
    }
  }
}
