# Find the Smallest Divisor Given a Threshold

## Starting approach

Try every divisor through M=max(nums), scanning n values per divisor: O(nM) time and O(1) space.

## Algorithm and interview explanation

Larger divisors can only decrease the sum. Search [1,M], retaining mid on success and discarding it on failure. For positive integers, (value−1)/divisor+1 gives the ceiling exactly.

## Dry run

Start at [1,9]. Divisor 5 gives sum 4, so high=5. Divisor 3 gives 6, so high=3. Divisor 2 gives 9, so low=3. Return 3.

## Complexity

O(n log(M+1)) time and O(1) extra space.

## Common mistake

Floor division understates the sum. Aggregate using long or stop as soon as the threshold is exceeded.
