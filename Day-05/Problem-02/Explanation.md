# Left and Right Sum Differences

## Starting approach

Scan the two sides separately for every position: O(n²) time and O(1) extra space beyond the result.

## Algorithm and interview explanation

Start with all values on the right. Moving the current value out of right leaves the strict suffix. Left still holds the strict prefix until the answer is written.

## Dry run

Total 10. At 2, the sides are 0 and 8. At 5, they are 2 and 3. At 3, they are 7 and 0. Their absolute differences are 8, 1 and 7.

## Time and space

O(n) time and O(1) auxiliary space beyond the O(n) returned array.

## Common mistake

Adding the current element to left before the comparison shifts every answer.
