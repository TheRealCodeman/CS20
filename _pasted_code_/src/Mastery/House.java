/*

Program: House.java          Last Date of this Revision: October 10, 2026

Purpose: An application that displays a house by calling three methods in order:
 addRoof() draws the roof, addBase() draws the walls and door, and addWalk()
 draws the walkway leading out from the door.

IPO:
 Input:   none
 Process: main() calls addRoof(), then addBase(), then addWalk()
          addRoof(): for each roof row, print the leading spaces, a /, the inside
                     (spaces, or underscores on the last row), and a \
          addBase(): for each wall row, print the walls with the door centred in
                     the bottom rows, using underscores on the last row
          addWalk(): for each walkway row, print the path one space further right
 Output:  a house made of keyboard characters: roof on top, base with a door in
          the middle, and a walkway below the door

Author: Christian
School: CHHS
Course: Computer Programming 20 - CSE2110 Second Language Programming 1

*/

package Mastery;

public class House {

  // Attributes
  private static final int ROOF_HEIGHT = 5; // rows in the roof
  private static final int INSIDE_WIDTH = 2 * (ROOF_HEIGHT - 1); // width between the walls
  private static final int BASE_HEIGHT = 4; // rows in the walls
  private static final int DOOR_HEIGHT = 3; // rows the door takes up, from the bottom
  private static final int DOOR_WIDTH = 2; // width inside the door frame
  private static final int WALK_LENGTH = 3; // rows in the walkway

  public static void main(String[] args) {
    addRoof();
    addBase();
    addWalk();
  }

  /*
   * Procedure: addRoof
   * Pre-condition:  ROOF_HEIGHT >= 2
   * Post-condition: prints the roof as a triangle; its bottom row is as wide as the base
   */
  private static void addRoof() {
    for (int row = 0; row < ROOF_HEIGHT; row++) {
      boolean lastRow = row == ROOF_HEIGHT - 1;
      System.out.println(" ".repeat(ROOF_HEIGHT - 1 - row) + "/"
          + (lastRow ? "_" : " ").repeat(2 * row) + "\\");
    }
  }

  /*
   * Procedure: addBase
   * Pre-condition: DOOR_HEIGHT <= BASE_HEIGHT and DOOR_WIDTH <= INSIDE_WIDTH - 2
   * Post-condition: prints the walls, with a door centred in the bottom DOOR_HEIGHT rows
   */
  private static void addBase() {
    int side = (INSIDE_WIDTH - DOOR_WIDTH - 2) / 2;

    for (int row = 0; row < BASE_HEIGHT; row++) {
      boolean lastRow = row == BASE_HEIGHT - 1;
      String middle;

      if (row < BASE_HEIGHT - DOOR_HEIGHT) {
        middle = " ".repeat(INSIDE_WIDTH);
      } else if (row == BASE_HEIGHT - DOOR_HEIGHT) {
        middle = " ".repeat(side) + " " + "_".repeat(DOOR_WIDTH)
            + " " + " ".repeat(side);
      } else if (lastRow) {
        middle = "_".repeat(side) + "|" + "_".repeat(DOOR_WIDTH)
            + "|" + "_".repeat(side);
      } else {
        middle = " ".repeat(side) + "|" + " ".repeat(DOOR_WIDTH)
            + "|" + " ".repeat(side);
      }

      System.out.println("|" + middle + "|");
    }
  }

  /*
   * Procedure: addWalk
   * Pre-condition: addBase() has just been called, so the walk starts under the door
   * Post-condition: prints a walkway that leads diagonally away from the door
   */
  private static void addWalk() {
    int doorStart = 1 + (INSIDE_WIDTH - DOOR_WIDTH) / 2;

    for (int row = 0; row < WALK_LENGTH; row++) {
      System.out.println(" ".repeat(doorStart + row) + ":".repeat(DOOR_WIDTH));
    }
  }
}

/* Screen Dump

Test Case 1: Successful output, main() calls addRoof(), addBase() and addWalk() in order
    /\
   /  \
  /    \
 /      \
/________\
|        |
|   __   |
|  |  |  |
|__|__|__|
    ::
     ::
      ::

Test Case 2: addRoof() alone (main() temporarily calls only addRoof())
    /\
   /  \
  /    \
 /      \
/________\

Test Case 3: addBase() alone (main() temporarily calls only addBase())
|        |
|   __   |
|  |  |  |
|__|__|__|

Test Case 4: addWalk() alone (main() temporarily calls only addWalk())
    ::
     ::
      ::

*/
