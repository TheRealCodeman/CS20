/*

Program: PlayerCard.java          Last Date of this Revision: December 4, 2026

Purpose: A server class that represents one playing card in a game of 21: the name shown to the
         player and the number of points the card is worth.

IPO:
 Input:   A card name (Ace, 2 through 10, Jack, Queen or King) and its point value, both passed
          to the constructor by GameOf21.

 Process: Store the name and value in private final fields so a card can never change after it is
          dealt, and report whether the card is an Ace so a Player can lower its value from 11 to
          1 when needed.

 Output:  The card's name, its point value, and whether it is an Ace.

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE3120 Object-Oriented Programming 1

*/

package Mastery;

/**
 * One playing card. GameOf21 creates PlayerCard objects when it deals, and each Player keeps the
 * cards it was dealt in its hand.
 */
public class PlayerCard {

  /*
   * Both fields are final because a dealt card never changes; only the hand total changes when a
   * Player decides to count an Ace as 1 instead of 11.
   */
  private final String name;
  private final int value;

  /**
   * Creates a card with the given name and point value.
   *
   * <p>pre: name is a card from the master card lookup table and value is its point value (Aces
   * are passed in as 11).
   *
   * <p>post: A PlayerCard object has been created.
   */
  PlayerCard(String name, int value) {
    this.name = name;
    this.value = value;
  }

  /** Returns the card's name, for example "Ace", "7" or "King". */
  public String getName() {
    return name;
  }

  /** Returns the card's point value. Aces return 11 because that is their default value. */
  public int getValue() {
    return value;
  }

  /**
   * Returns true when this card is an Ace. A Player uses this to count how many cards can drop
   * from 11 to 1 when its total goes above 21.
   */
  public boolean isAce() {
    return name.equals("Ace");
  }

  /**
   * Returns the card's name. Printing a list of cards therefore shows "[Ace, 9]", the same output
   * the program produced before cards became objects.
   */
  @Override
  public String toString() {
    return name;
  }
}
