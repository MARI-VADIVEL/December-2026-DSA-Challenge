# Relative Sort Array

## Starting approach

For each priority value scan arr1, then sort the leftovers. O(nm + n log n) time and O(n) storage.

## Optimal approach and interview explanation

A frequency bucket records how many copies to emit. Drain priority buckets first. A scan from 0 upward then emits precisely the leftover values in ascending order.

## Dry run

Counts: 4 occurs twice, the others once. Drain 4 twice, then 3. The first nonempty numeric buckets left are 1 and 2.

## Time and space complexity

O(n+m+U) time and O(U) extra space for U=1001 buckets. The result reuses arr1.

## Common mistake

Clearing each priority bucket prevents its values being written again.
