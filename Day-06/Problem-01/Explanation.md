# Maximum Count of Positive Integer and Negative Integer

## Starting approach

Scan the array and count both signs in O(n) time and O(1) space.

## Algorithm and interview explanation

A lower bound is the first position whose value reaches a target, or n when none does. The lower bound of 0 equals the negative count. Subtract the lower bound of 1 from n for the positive count.

## Dry run

For target 0, the midpoint at index 2 qualifies. Indices 0 and 1 are negative, so the boundary is 2. For target 1, indices 2 and 3 are zero and index 4 qualifies. Return max(2,5−4)=2.

## Complexity

O(log n) time and O(1) extra space.

## Common mistake

Using a single boundary counts zeros as one sign.
