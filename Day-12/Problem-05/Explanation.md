# Find the K-th Character in String Game II

## Baseline

Explicitly append each transformed copy, stopping at the first doubling that covers k. This needs O(k) time and space (for k = 1, return immediately).

## Algorithm and correctness

After operation i the new half begins at zero-based index 2^i. Stripping that offset maps a requested character back to its source. Bit i of the original index records whether the path enters that copy. Add its shift exactly once. All shifts commute, so the loop can read bits from low to high.

## Dry run

For k=6, index 5 is 101₂. Operations 0 and 2 each add one shift. Operation 1 contributes nothing. Starting at a gives c. The built words are a → ab → abab → ababbcbc.

## Complexity

O(1 + log k) time and O(1) auxiliary space.

## Interview revision

Connect this path to the grammar exercise. Each set bit selects a right turn, but the turn now has a weight.

**Common mistake**　Use a long for the index. Computing 2^100 overflows long and is unnecessary. Wrap after 26 increments.
