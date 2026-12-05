# Maximum Sum of Distinct Subarrays With Length K

## Starting approach

Build a fresh set and sum for each window in expected O(nk) time and O(k) space.

## Optimal approach and interview explanation

Slide an exact-width window, updating both its sum and frequencies. With k positions, k frequency keys imply each occurs exactly once. Compare only those sums.

## Dry run

Window [4,4,2] sums to 10 but has two keys. One 4 leaves and 3 enters; [4,2,3] has three keys and sums to 9.

## Complexity

Expected O(n) time and O(k) extra space.

## Common mistake

An int sum can overflow. Removing the key too early also miscounts distinct values.
