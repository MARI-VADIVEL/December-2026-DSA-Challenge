# Valid Perfect Square

## Starting approach

Try increasing roots until the square reaches num in O(√num) time and O(1) space.

## Algorithm and interview explanation

Search for a matching root between 1 and num. A square below the target rules out this root and every smaller one; a larger square rules out this root and every larger one.

## Dry run

For 49 the candidate midpoints are 25, 12, 6, 9, then 7. The square of 6 is too small, the square of 9 too large, and 7² equals 49.

## Complexity

O(log num) time and O(1) extra space.

## Common mistake

Assigning mid * mid to a long after int multiplication still allows overflow.
