# Insert Interval

## Starting approach

Append the interval, sort, and merge in O(n log n) time and O(n) space.

## Optimal approach and interview explanation

Every interval ending before the inserted start is safe to copy. A start at or before its expanding end intersects it. Once a start is too far right, all later intervals can be copied directly.

## Dry run

[1,2] touches [2,7], extending the start to 1. [4,5] lies inside [1,7]. [8,9] starts beyond 7, so append [1,7] and then [8,9].

## Time and space complexity

O(n) time and O(n) result storage.

## Common mistake

Use strict < for the before group so a shared endpoint reaches the merge phase.
