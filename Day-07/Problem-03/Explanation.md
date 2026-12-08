# Merge Intervals

## Starting approach

With the given bounded coordinates, scan a coverage table at doubled coordinates to distinguish gaps between adjacent integers. O(nU+U) time and O(U) space if each interval is painted directly.

## Optimal approach and interview explanation

After sorting, the current interval holds the rightmost connected group. A start beyond its end finalizes it, since every later start is even larger. Otherwise extend its end if needed.

## Dry run

Sort to [1,4],[4,7],[9,9]. Start 4 touches end 4, extending the group to [1,7]. Start 9 opens the second group.

## Time and space complexity

O(n log n) time and O(n) space including result and sorting workspace. Sorting changes input order.

## Common mistake

Replacing the end with a smaller nested end can incorrectly split the union.
