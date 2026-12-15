/*

Program: Analysis.java          Last Date of this Revision: December 14, 2026

Purpose: An application that collects validated integers in [1, 50] until sentinel 99 and computes
count, minimum, maximum, range, average, median, and a 5-unit range histogram.

IPO:
 Input:   Integers from 1 to 50, sentinel 99 to terminate, plus any invalid/out-of-range entries
 Process: Validate each entry (reject non-integers and numbers outside [1..50, 99], otherwise
          re-prompt), store data values in a dynamic list, compute statistics and median, and tally
          values into fixed 5-unit buckets
 Output:  Count, minimum, maximum, range, average (%.2f), median (%.2f), and a 5-unit histogram
          (or a no-data message if terminated immediately)

Author: Christian
School: CHHS
Course: Data Structures 1 (CSE2120)

*/

package Mastery;

import java.util.ArrayList;
import java.util.Collections;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Collects bounded integers from standard input and computes summary statistics, median, range, and
 * a 5-unit range histogram for CSE2120 (Data Structures 1).
 */
public final class Analysis {

  private static final int SENTINEL_EXIT = 99;
  private static final int MIN_VALUE = 1;
  private static final int MAX_VALUE = 50;
  private static final int BUCKET_SIZE = 5;

  /** Immutable record storing computed statistics over a non-empty dataset. */
  private record SummaryStats(int count, int min, int max, int range, double average, double median) {}

  private Analysis() {}

  /**
   * Prompts until a valid integer in {@code [min, max]} or {@code sentinel} is read.
   *
   * <p>Pre-condition: {@code scanner != null} and {@code min <= max}.
   *
   * <p>Post-condition: Returns an integer equal to {@code sentinel} or within {@code [min, max]},
   * leaving {@code scanner} ready for the next token.
   */
  private static int readValidInput(
      Scanner scanner, String prompt, int min, int max, int sentinel) {
    while (true) {
      System.out.print(prompt);

      try {
        int value = scanner.nextInt();
        if (value == sentinel || (value >= min && value <= max)) {
          return value;
        }
        System.out.printf(
            "Out of range. Enter a value from %d to %d, or %d to finish.%n%n", min, max, sentinel);
      } catch (InputMismatchException e) {
        System.out.printf("Invalid input. Enter an integer.%n%n");
        // Discard invalid token so the scanner does not loop infinitely on bad input.
        scanner.nextLine();
      }
    }
  }

  /**
   * Computes count, min, max, range, average, and median from a non-empty list.
   *
   * <p>Pre-condition: {@code values != null} and {@code !values.isEmpty()}.
   *
   * <p>Post-condition: Returns a populated {@link SummaryStats} record without altering the element
   * order of {@code values}.
   */
  private static SummaryStats computeStats(List<Integer> values) {
    // Sort a defensive copy so caller order stays intact while finding min, max, and median.
    List<Integer> sorted = new ArrayList<>(values);
    Collections.sort(sorted);

    int min = sorted.get(0);
    int max = sorted.get(sorted.size() - 1);
    int range = max - min;

    // Accumulate in long to avoid overflow before computing the floating-point average.
    long sum = 0;
    for (int value : values) {
      sum += value;
    }
    double average = (double) sum / values.size();

    int mid = sorted.size() / 2;
    double median =
        (sorted.size() % 2 == 1)
            ? sorted.get(mid)
            : (sorted.get(mid - 1) + sorted.get(mid)) / 2.0;

    return new SummaryStats(values.size(), min, max, range, average, median);
  }

  /**
   * Prints a text histogram over fixed-width buckets across {@code [minVal, maxVal]}.
   *
   * <p>Pre-condition: {@code values != null}, {@code minVal <= maxVal}, and {@code bucketSize > 0}.
   *
   * <p>Post-condition: Writes bucket counts and bar representations to standard output.
   */
  private static void printHistogram(List<Integer> values, int minVal, int maxVal, int bucketSize) {
    int bucketCount = (maxVal - minVal + bucketSize) / bucketSize;
    // Static array provides fixed-size O(1) frequency indexing across 5-unit ranges.
    int[] counts = new int[bucketCount];

    for (int value : values) {
      if (value >= minVal && value <= maxVal) {
        int bucketIndex = (value - minVal) / bucketSize;
        counts[bucketIndex]++;
      }
    }

    System.out.println("\nHistogram (5-unit ranges):");
    for (int i = 0; i < bucketCount; i++) {
      int start = minVal + i * bucketSize;
      int end = Math.min(start + bucketSize - 1, maxVal);
      System.out.printf("%2d-%2d (%2d): %s%n", start, end, counts[i], "*".repeat(counts[i]));
    }
  }

  /** Runs the interactive data-collection and statistical reporting workflow. */
  public static void main(String[] args) {
    // Dynamic array (ArrayList) grows with each accepted sample until sentinel 99 is entered.
    List<Integer> analysisArray = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    while (true) {
      String prompt =
          String.format(
              "Enter a number from %d to %d (enter %d to terminate): ",
              MIN_VALUE, MAX_VALUE, SENTINEL_EXIT);
      int input = readValidInput(scanner, prompt, MIN_VALUE, MAX_VALUE, SENTINEL_EXIT);

      if (input == SENTINEL_EXIT) {
        break;
      }
      // Append only non-sentinel values so 99 never enters statistical calculations.
      analysisArray.add(input);
    }

    if (analysisArray.isEmpty()) {
      System.out.println("\nNo values recorded before termination.");
      return;
    }

    SummaryStats stats = computeStats(analysisArray);

    System.out.printf("%nCount:   %d%n", stats.count());
    System.out.printf("Minimum: %d%n", stats.min());
    System.out.printf("Maximum: %d%n", stats.max());
    System.out.printf("Range:   %d%n", stats.range());
    System.out.printf("Average: %.2f%n", stats.average());
    System.out.printf("Median:  %.2f%n", stats.median());

    printHistogram(analysisArray, MIN_VALUE, MAX_VALUE, BUCKET_SIZE);
  }
}

/* Screen Dump

Test Case 1: Successful output (odd count median = 10, sorted [5, 10, 25])
Enter a number from 1 to 50 (enter 99 to terminate): 10
Enter a number from 1 to 50 (enter 99 to terminate): 25
Enter a number from 1 to 50 (enter 99 to terminate): 5
Enter a number from 1 to 50 (enter 99 to terminate): 99

Count:   3
Minimum: 5
Maximum: 25
Range:   20
Average: 13.33
Median:  10.00

Histogram (5-unit ranges):
 1- 5 ( 1): *
 6-10 ( 1): *
11-15 ( 0):
16-20 ( 0):
21-25 ( 1): *
26-30 ( 0):
31-35 ( 0):
36-40 ( 0):
41-45 ( 0):
46-50 ( 0):

Test Case 2: Boundaries held (lower bound 1, bucket edges 5 and 6, upper bound 50; even median)
Enter a number from 1 to 50 (enter 99 to terminate): 1
Enter a number from 1 to 50 (enter 99 to terminate): 5
Enter a number from 1 to 50 (enter 99 to terminate): 6
Enter a number from 1 to 50 (enter 99 to terminate): 50
Enter a number from 1 to 50 (enter 99 to terminate): 99

Count:   4
Minimum: 1
Maximum: 50
Range:   49
Average: 15.50
Median:  5.50

Histogram (5-unit ranges):
 1- 5 ( 2): **
 6-10 ( 1): *
11-15 ( 0):
16-20 ( 0):
21-25 ( 0):
26-30 ( 0):
31-35 ( 0):
36-40 ( 0):
41-45 ( 0):
46-50 ( 1): *

Test Case 3: Lower and upper boundaries broken (0 and 51 rejected, then valid 12 and 99)
Enter a number from 1 to 50 (enter 99 to terminate): 0
Out of range. Enter a value from 1 to 50, or 99 to finish.

Enter a number from 1 to 50 (enter 99 to terminate): 51
Out of range. Enter a value from 1 to 50, or 99 to finish.

Enter a number from 1 to 50 (enter 99 to terminate): 12
Enter a number from 1 to 50 (enter 99 to terminate): 99

Count:   1
Minimum: 12
Maximum: 12
Range:   0
Average: 12.00
Median:  12.00

Histogram (5-unit ranges):
 1- 5 ( 0):
 6-10 ( 0):
11-15 ( 1): *
16-20 ( 0):
21-25 ( 0):
26-30 ( 0):
31-35 ( 0):
36-40 ( 0):
41-45 ( 0):
46-50 ( 0):

Test Case 4: Illogical input (-4, abc, 0 rejected, then valid 8 and sentinel 99)
Enter a number from 1 to 50 (enter 99 to terminate): -4
Out of range. Enter a value from 1 to 50, or 99 to finish.

Enter a number from 1 to 50 (enter 99 to terminate): abc
Invalid input. Enter an integer.

Enter a number from 1 to 50 (enter 99 to terminate): 0
Out of range. Enter a value from 1 to 50, or 99 to finish.

Enter a number from 1 to 50 (enter 99 to terminate): 8
Enter a number from 1 to 50 (enter 99 to terminate): 99

Count:   1
Minimum: 8
Maximum: 8
Range:   0
Average: 8.00
Median:  8.00

Histogram (5-unit ranges):
 1- 5 ( 0):
 6-10 ( 1): *
11-15 ( 0):
16-20 ( 0):
21-25 ( 0):
26-30 ( 0):
31-35 ( 0):
36-40 ( 0):
41-45 ( 0):
46-50 ( 0):

Test Case 5: Immediate termination (empty list guard)
Enter a number from 1 to 50 (enter 99 to terminate): 99

No values recorded before termination.

 */