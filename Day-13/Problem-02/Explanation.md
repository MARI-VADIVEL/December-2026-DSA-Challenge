# Subsets II

## Baseline

Enumerate all 2^n index masks, build each sorted subset, and use a set to merge duplicates. This costs O(n·2^n) time even when every input value is equal.

## Algorithm and correctness

After sorting, choose the earliest available copy of a value at each depth. Later equal siblings would generate the same suffix choices. A deeper call may still take the next equal value, so subsets containing multiple copies remain reachable. Take a snapshot when emitting a path.

## Dry run

From [1,2,2], emit []. Choose 1, emit [1], then [1,2] and [1,2,2]. Undo to []. Choose the first 2, emit [2] and [2,2]. Skip the second root-level 2.

## Complexity

Worst-case O(n·2^n) time, optimal when all values are distinct because the output has n·2^(n−1) elements. O(n) auxiliary space for the copy, path and stack, plus the returned subsets.

## Interview revision

Use [2,2] to distinguish a duplicate sibling choice from a valid deeper choice.

**Common mistake**　Skipping an equal value at every depth loses [2,2]. Saving the mutable path itself makes answers change later.

## Interview check — multiset subset counts

For [1,1,2], choose zero, one or two ones and zero or one two. These choices give six distinct subsets.

For frequencies a and b, the count is (a+1)(b+1). Checking how many copies of each value appear distinguishes duplicate output from a missing combination, regardless of list order.

[Run the example family](PropertyTest.java) with the daily test runner.
