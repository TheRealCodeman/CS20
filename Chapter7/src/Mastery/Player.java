/*

Program: Player.java          Last Date of this Revision: December 4, 2026

Purpose: A server class that represents one participant in a game of 21 (the user or the AI) and
         the hand of PlayerCard objects that participant holds.

IPO:
 Input:   PlayerCard objects handed to addCard() by GameOf21 as they are dealt.

 Process: Keep the cards in the order they were dealt and calculate the hand total, counting each
          Ace as 11 and then lowering Aces to 1, one at a time, while the total is above 21.

 Output:  The list of cards in the hand, the first card dealt, and the hand total.

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE3120 Object-Oriented Programming 1

*/

package Mastery;

import java.util.ArrayList;
import java.util.List;

/**
 * A participant in a round of 21. GameOf21 (the client) creates one Player for the user and one for
 * the AI, deals PlayerCard objects to them, and asks each Player for its total.
 */
public class Player {

  /*
   * An ArrayList keeps the cards in the order they were dealt, which is what the earlier HashMap
   * with keys 1, 2, 3... was used for, without having to manage the keys by hand.
   */
  private final List<PlayerCard> hand = new ArrayList<>();

  /**
   * Adds a newly dealt card to the end of this player's hand.
   *
   * <p>pre: card is not null.
   *
   * <p>post: The hand holds one more card.
   */
  public void addCard(PlayerCard card) {
    hand.add(card);
  }

  /**
   * Returns the cards in this hand in the order they were dealt. The list is read-only so other
   * classes can display the hand but cannot change it.
   */
  public List<PlayerCard> getCards() {
    return List.copyOf(hand);
  }

  /** Returns the first card this player was dealt, which is the AI's face-up card. */
  public PlayerCard getFirstCard() {
    return hand.get(0);
  }

  /**
   * Calculates the mathematical total of a player's hand. This method accounts for hard and soft
   * numbers under the blackjack/21 rule, including the flexible value of Aces.
   *
   * <p>pre: none
   *
   * <p>post: The hand total has been returned, with as many Aces counted as 1 as needed to keep
   * the total at 21 or below when possible.
   */
  public int calculateTotal() {
    int total = 0;
    int aceCount = 0;

    // Initially adds each Ace as 11, making the total soft.
    for (PlayerCard card : hand) {
      total += card.getValue();

      if (card.isAce()) {
        aceCount++;
      }
    }

    /*
     * Converts previous Aces from 11 to 1 when keeping them at 11 would result in a total above
     * 21. This makes the total harder. Subtracting 10 changes only the Ace's contribution and
     * keeps every other card's value in the total.
     */
    while (total > 21 && aceCount > 0) {
      total -= 10;
      aceCount--;
    }

    return total;
  }
}
