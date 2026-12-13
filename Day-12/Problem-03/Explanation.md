# K-th Symbol in Grammar

## Baseline

Generate each successive row until row n. The last row has 2^(n−1) symbols, so time and space are O(2^n).

## Algorithm and correctness

At zero-based index j the parent is j / 2. An even child copies its parent and an odd child flips it. Reading the low bits while climbing therefore flips exactly once per set bit. The root is zero. The row only bounds the valid index.

## Dry run

Row 4, position 6 has index 5 (101₂). Follow indices 5 → 2 → 1 → 0. The edges flip, copy, flip. Two flips yield 0.

## Complexity

O(1) time and space for Java int. Counting bits manually takes O(log k) time and O(1) space.

## Interview revision

Describe the parent recurrence before simplifying the path to a population count.

**Common mistake**　Taking the bit count of the one-based position shifts every answer.
