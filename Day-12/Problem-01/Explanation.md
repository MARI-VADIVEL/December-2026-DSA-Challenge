# Sum of All Subset XOR Totals

## Baseline

At index i, recurse once with the current XOR and once with current XOR ^ nums[i]. At the end return the current XOR. Adding the leaves costs O(2^n) time and O(n) stack space.

## Algorithm and correctness

For any bit present in at least one value, choose one index carrying that bit. Toggling its membership is a bijection between subsets with that XOR bit clear and set. Exactly half of the subsets contribute the bit. OR collects the present bits, so multiply the OR by 2^(n−1).

## Dry run

For [2,3], the leaves give 0, 2, 3, 1. Their sum is 6. The OR is 3 and each present bit contributes in two subsets, giving 3 × 2 = 6.

## Complexity

O(n) time and O(1) auxiliary space.

## Interview revision

Explain how toggling a single index turns an exponential recursion into a count per bit.

**Common mistake**　Equal values occupy distinct positions. Deduplicating them changes the answer.

## Interview check — subset XOR multiplicity

For [1,2], the four XORs sum to 6. Appending another 1 doubles the sum to 12.

Pair subsets by toggling one index containing a given bit. Exactly half have that bit set in their XOR. Duplicating an existing value preserves the available bits and doubles the number of subsets.

[Run the example family](PropertyTest.java) with the daily test runner.
