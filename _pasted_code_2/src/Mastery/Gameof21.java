package Mastery;



import java.util.Scanner;

import java.util.Random;



// This is a personal preference to make mapping numbers to cards & indexing easy

import java.util.HashMap;



public class Gameof21 {

	

	private Scanner scanner = new Scanner(System.in);

	

	final HashMap <Integer, String> cardMap = new HashMap<>();

	cardMap.put(1, "Ace");

    cardMap.put(2, "Two");

    cardMap.put(3, "Three");

    cardMap.put(4, "Four");

    cardMap.put(5, "Five");

    cardMap.put(6, "Six");

    cardMap.put(7, "Seven");

    cardMap.put(8, "Eight");

    cardMap.put(9, "Nine");

    cardMap.put(10, "Ten");

    cardMap.put(11, "Jack");

    cardMap.put(12, "Queen");

    cardMap.put(13, "King");



	/* This debugs all faulty inputs by call and with appropriate arguments plugged to avoid repetitive

	 * loop-containing-try-catch-blocks. Also prompts the user until a valid integer within [min, max] is entered.

	 */

	private final int getValidInt(String prompt, int min, int max) {

		while (true) {

			System.out.print(prompt);

			try {

				int value = scanner.nextInt();

				if (value >= min && value <= max) {

					return value;

				}

				else 

				{

					System.out.println("That number wasn't mapped to anything.");

				}

				System.out.println("Please enter a number between " + min + " and " + max + ".\n");

			} catch (Exception e) {

				System.out.println("Error: " + e + "\nYou cannot enter non-integers. Try again!\n");

				scanner.nextLine(); // Clear invalid input from scanner buffer

			}

		}

	}	

	

	// Repeatable method to tell user if they under 21 (still playing) or over 21 (busted)

	private final int isPlaying(int card1, int card2, int card3)

	{

		if (card1, card2, card3 == "Ace") 

		{

			

		}

	}



    // Create a random object

    Random random = new Random();



	void runGameOf21() 

	{

		int choice = getValidInt("Navigate using number keys then enter:\n" + "0. Quit\n" + "1. Start a new round\n"

				+ "2. Rules of the game\n", 0, 6);

		

		switch (choice) 

		{

		case 0:

			System.out.print("Goodbye!");

			System.exit(0);

			break;



        case 1:

        	String playerCard1 = cardMap.get(random.nextInt(1, cardMap.size()));

            String playerCard2 = cardMap.get(random.nextInt(1, cardMap.size())); 

            String playerCard3 = cardMap.get(random.nextInt(1, cardMap.size()));

            

        	// Check if player accepts 3rd card or not

            int thirdHand = getValidInt("New round! Type whether you raise or stay:\n"

                        + "    1. Stay"

                        + "    2. Raise", 0, 1);

            

            if (thirdHand == 1)

            {

            	System.out.println("\nYou recieved a " + playerCard1 + " and " + playerCard2);

            	

            }

		

		

		}

		

	}

	

}