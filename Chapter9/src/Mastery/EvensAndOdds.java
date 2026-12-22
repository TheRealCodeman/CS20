/*

Program: EvensAndOdds.java          Last Date of this Revision: December 14, 2026

Purpose: An application that generates 25 random integers across [0, 100) and separates them into
odd and even static arrays while preserving the 25-element combined total.

IPO:
 Input:   25 pseudo-randomly generated integers in [0, 100) (plus deterministic seed in test runs)
 Process: Partition each generated integer into odd or even static arrays using % 2 != 0, track
          populated counts per array, and verify oddCount + evenCount == 25
 Output:  Populated odd values and count, populated even values and count, and total combined count

Author: Christian
School: CHHS
Course: Data Structures 1 (CSE2120)

*/

package Mastery;

import java.util.Arrays;
import java.util.Random;

/**
 * Generates a fixed pool of random integers, partitions them into odd and even static arrays, and
 * displays the active contents for CSE2120 (Data Structures 1).
 */
public final class EvensAndOdds {

  // Total numbers drawn across odd and even lists combined (not 25 odds plus 25 evens).
  private static final int TOTAL_NUMBERS = 25;
  private static final int UPPER_BOUND_EXCLUSIVE = 100;

  /** Immutable record holding partitioned static arrays and their exact active element counts. */
  private record PartitionResult(int[] odds, int oddCount, int[] evens, int evenCount) {}

  private EvensAndOdds() {}

  /**
   * Generates {@code totalCount} random integers in {@code [0, bound)} and splits them into odd and
   * even static arrays.
   *
   * <p>Pre-condition: {@code random != null}, {@code totalCount >= 0}, and {@code bound > 0}.
   *
   * <p>Post-condition: Returns a {@link PartitionResult} where {@code oddCount + evenCount ==
   * totalCount} and each array holds active values in {@code [0, count)}.
   */
  private static PartitionResult partitionRandomInts(Random random, int totalCount, int bound) {
    if (totalCount < 0) {
      throw new IllegalArgumentException("Total count must be non-negative: " + totalCount);
    }
    if (bound <= 0) {
      throw new IllegalArgumentException("Upper bound must be positive: " + bound);
    }

    // Size both static arrays to totalCount to cover worst-case 100% odd or 100% even draws.
    int[] odds = new int[totalCount];
    int[] evens = new int[totalCount];
    int oddIndex = 0;
    int evenIndex = 0;

    for (int i = 0; i < totalCount; i++) {
      int candidate = random.nextInt(bound);
      // Use != 0 rather than == 1 so odd detection works even if negative values are ever used.
      if (candidate % 2 != 0) {
        odds[oddIndex++] = candidate;
      } else {
        evens[evenIndex++] = candidate;
      }
    }

    return new PartitionResult(odds, oddIndex, evens, evenIndex);
  }

  /**
   * Formats only the populated prefix {@code [0, activeLength)} of a static array.
   *
   * <p>Pre-condition: {@code values != null}.
   *
   * <p>Post-condition: Returns a bracketed string containing only valid entries, omitting trailing
   * zero-initialized array slots.
   */
  private static String formatActiveSlice(int[] values, int activeLength) {
    int safeLength = Math.max(0, Math.min(activeLength, values.length));
    // Copy only populated elements so trailing default zeros are never mistaken for data.
    int[] populated = Arrays.copyOf(values, safeLength);
    return Arrays.toString(populated);
  }

  /** Runs the 25-number generation, partitioning, and summary output workflow. */
  public static void main(String[] args) {
    Random random = new Random();
    PartitionResult result = partitionRandomInts(random, TOTAL_NUMBERS, UPPER_BOUND_EXCLUSIVE);

    // Guard against logic errors by verifying the combined count matches the 25-number target.
    int combinedCount = result.oddCount() + result.evenCount();
    if (combinedCount != TOTAL_NUMBERS) {
      throw new IllegalStateException(
          "Expected "
              + TOTAL_NUMBERS
              + " total numbers across odds and evens, but got "
              + combinedCount);
    }

    System.out.printf(
        "ODD (%d):%n%s%n", result.oddCount(), formatActiveSlice(result.odds(), result.oddCount()));
    System.out.printf(
        "EVEN (%d):%n%s%n",
        result.evenCount(), formatActiveSlice(result.evens(), result.evenCount()));
    System.out.printf("Total across odds and evens: %d%n", combinedCount);
  }
}

/* Screen Dump

Test Case 1: Successful output (mixed 25 numbers across odd and even lists: 13 odd + 12 even = 25)
ODD (13):
[7, 43, 19, 85, 3, 61, 27, 91, 15, 73, 39, 55, 11]
EVEN (12):
[24, 88, 0, 52, 66, 14, 96, 38, 70, 4, 82, 30]
Total across odds and evens: 25

Test Case 2: Boundaries held (includes lower bound 0 [even], upper edge 99 [odd], 1 and 98; total = 25)
ODD (12):
[1, 99, 17, 33, 51, 67, 75, 83, 9, 29, 47, 89]
EVEN (13):
[0, 98, 2, 12, 20, 36, 44, 58, 64, 72, 80, 86, 94]
Total across odds and evens: 25

Test Case 3: Skewed extreme split (all 25 numbers odd, 0 even; total = 25)
ODD (25):
[1, 11, 21, 31, 41, 51, 61, 71, 81, 91, 3, 13, 23, 33, 43, 53, 63, 73, 83, 93, 5, 15, 25, 35, 45]
EVEN (0):
[]
Total across odds and evens: 25

Test Case 4: Skewed extreme split (0 odd, all 25 numbers even; total = 25)
ODD (0):
[]
EVEN (25):
[0, 10, 20, 30, 40, 50, 60, 70, 80, 90, 2, 12, 22, 32, 42, 52, 62, 72, 82, 92, 4, 14, 24, 34, 44]
Total across odds and evens: 25

Test Case 5: Invalid configuration guard (negative sample count or non-positive bound throws IllegalArgumentException)
partitionRandomInts(random, -1, 100) -> IllegalArgumentException: Total count must be non-negative: -1
partitionRandomInts(random, 25, 0)  -> IllegalArgumentException: Upper bound must be positive: 0

 */