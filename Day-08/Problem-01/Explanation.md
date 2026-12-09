# Convert Binary Number in a Linked List to Integer

## Baseline

Build a binary string and parse it in base two. Both passes take O(n) time and the string uses O(n) space.

## Optimal approach and interview explanation

The accumulator equals the value of the prefix already read. Appending b changes that value from v to 2v + b. Thirty bits fit in a signed int.

## Dry run

Start at 0. Read 1 → 1, then 1 → 3, then 0 → 6, then 1 → 13.

## Complexity

O(n) time and O(1) auxiliary space.

## Common mistake

Treating the head as the least significant bit reverses the weights.
