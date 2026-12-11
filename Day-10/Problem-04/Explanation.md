# Sum of Subarray Minimums

## Direct solution

Extend each start one element at a time, maintaining the running minimum. O(n²) time and O(1) space.

## Optimal algorithm and interview explanation

A pop fixes two boundaries: the previous strictly smaller value on the left, and the first smaller-or-equal value on the right. The product of the distances counts subarrays owned by this occurrence. Equal minima belong to the rightmost one. A final flush gives all surviving indices right boundary n.

## Dry run

At the second 2, pop index 0: 2×1×1 = 2. At 1, pop index 1: 2×2×1 = 4. Flush index 2: 1×3×1 = 3. Sum = 9.

## Complexity

O(n) time and O(n) auxiliary space.

## Common mistake

Using strict comparisons on both boundaries can double-count equal minima. Promote to long before multiplying.
