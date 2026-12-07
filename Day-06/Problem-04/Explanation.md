# Single Element in a Sorted Array

## Starting approach

XOR every value to cancel all pairs in O(n) time and O(1) space.

## Algorithm and interview explanation

Keep even search endpoints. Before the singleton, an even index starts a matching pair. At or after the singleton, that alignment fails. A match skips both entries. A mismatch keeps mid as a possible answer.

## Dry run

From [0,6], midpoint 3 rounds to 2. Values 3 and 4 differ, so high becomes 2. Midpoint 1 rounds to 0. The two 1s match, so low becomes 2. Return nums[2].

## Complexity

O(log n) time and O(1) extra space.

## Common mistake

Reading mid+1 after the search interval has collapsed would go out of range for a last-position singleton.
