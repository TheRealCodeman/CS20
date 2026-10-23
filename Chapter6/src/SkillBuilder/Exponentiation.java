package SkillBuilder;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Exponentiation {

	private static final DecimalFormat FORMAT = new DecimalFormat("#,##0.######");
	private static final double SCIENTIFIC_ABOVE = 1e15; // larger results use scientific notation
	private static final double SCIENTIFIC_BELOW = 1e-6; // smaller results use scientific notation
	private static final Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		double base = getBase("Enter the base (any number): ");
		int exponent = getExponent("Enter the exponent (a whole number): ");

		// 0 to a negative power means dividing by 0
		if (base == 0 && exponent < 0) {
			System.out.println("0 ^ " + exponent + " is undefined: it would mean dividing by 0.");
		} else {
			String expression = showBase(base) + " ^ " + exponent;
			double result = powerOf(base, exponent);
			if (Double.isInfinite(result)) {
				System.out.println(expression
						+ " is too large to store in a double (more than about 1.8 x 10^308).");
			} else if (result == 0 && base != 0) {
				System.out.println(expression
						+ " is too small to store in a double (under about 4.9 x 10^-324), so it rounds to 0.");
			} else {
				System.out.println(expression + " = " + display(result));
			}
		}

		scanner.close();
	}

	// Returns a valid base (any real number)
	private static double getBase(String prompt) {
		while (true) {
			try {
				System.out.print(prompt);
				double base = scanner.nextDouble();

				// Rejects "NaN" and "Infinity"
				if (Double.isFinite(base)) {
					return base;
				}
				System.out.println("The base must be a real number. Re-enter: ");
			} catch (InputMismatchException e) {
				System.out.println("Cannot use letters or other symbols in place of a number. Re-enter: ");
				scanner.nextLine(); // clear the bad input
			}
		}
	}

	// Returns a valid whole-number exponent
	private static int getExponent(String prompt) {
		while (true) {
			try {
				System.out.print(prompt);
				return scanner.nextInt();
			} catch (InputMismatchException e) {
				System.out.println("The exponent must be a whole number from -2147483648 to 2147483647. Re-enter: ");
				scanner.nextLine(); // clear the bad input
			}
		}
	}

	// Returns base raised to the power of exponent, using repeated squaring
	private static double powerOf(double base, int exponent) {
		// A long holds -exponent safely, even when exponent is -2147483648
		long remaining = Math.abs((long) exponent);
		double result = 1;
		double square = base;

		// Repeated squaring: about 31 passes at most, instead of up to 2 billion
		while (remaining > 0) {
			if (remaining % 2 == 1) {
				result *= square;
			}
			square *= square;
			remaining /= 2;
		}

		return exponent < 0 ? 1 / result : result;
	}

	// Returns the base exactly as entered, in brackets if negative
	private static String showBase(double base) {
		String text;
		if (Math.abs(base) >= SCIENTIFIC_ABOVE) {
			text = String.format("%.6e", base);
		} else {
			text = BigDecimal.valueOf(base).stripTrailingZeros().toPlainString();
		}
		return base < 0 ? "(" + text + ")" : text;
	}

	// Returns the result with up to 6 decimals, or in scientific notation if very large or small
	private static String display(double result) {
		double size = Math.abs(result);
		if (size >= SCIENTIFIC_ABOVE || (size > 0 && size < SCIENTIFIC_BELOW)) {
			return String.format("%.6e", result);
		}
		return FORMAT.format(result);
	}
}
