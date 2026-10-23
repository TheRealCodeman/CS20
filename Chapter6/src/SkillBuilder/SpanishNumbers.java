package SkillBuilder;

public class SpanishNumbers {

	private static final int FIRST_NUMBER = 1;
	private static final int LAST_NUMBER = 10;

	public static void main(String[] args) {
		System.out.println("Numbers 1 to 10 in Spanish:");

		// Call the method ten times, once for each number
		for (int number = FIRST_NUMBER; number <= LAST_NUMBER; number++) {
			displaySpanish(number);
		}
	}

	// Prints the number and its Spanish word (1 to 10)
	private static void displaySpanish(int number) {
		String word;

		switch (number) {
			case 1:
				word = "uno";
				break;
			case 2:
				word = "dos";
				break;
			case 3:
				word = "tres";
				break;
			case 4:
				word = "cuatro";
				break;
			case 5:
				word = "cinco";
				break;
			case 6:
				word = "seis";
				break;
			case 7:
				word = "siete";
				break;
			case 8:
				word = "ocho";
				break;
			case 9:
				word = "nueve";
				break;
			case 10:
				word = "diez";
				break;
			default:
				System.out.println(number + " is outside 1 to 10, so it has no word in this list.");
				return;
		}

		System.out.println(number + " " + word);
	}
}
