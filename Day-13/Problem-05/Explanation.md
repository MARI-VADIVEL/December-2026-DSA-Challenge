# N-Queens II

## Baseline

Try all n! column permutations and check each pair of queens. This costs O(n²·n!) time and O(n) auxiliary space.

## Algorithm and correctness

Each recursion level fixes one row. The union of three masks forbids every attacked square in that row. Pick the lowest legal bit, remove it from the local choices, then pass updated masks by value. Each legal placement has exactly one sequence of column choices. Filling all columns means n rows have been placed.

## Dry run

For n=4, start in column 1. Row 1 can take column 3, row 2 takes column 0, and row 3 takes column 2. This gives one leaf. The branch starting at column 2 yields the mirror. Starts 0 and 3 exhaust their choices.

## Complexity

O(n!) time as an upper bound on the permutation search tree with constant-time mask operations per edge. O(n) stack space.

## Interview revision

Explain why the lack of shared mutable arrays makes an explicit undo unnecessary.

**Common mistake**　Mask the complement to the low n bits. Adding attacks without shifting them treats diagonals like columns.

## Interview check — queen reflection pairs

For a four-column board, the placements [2,4,1,3] and [3,1,4,2] reflect into each other.

Vertical reflection preserves attacks. For n greater than one a fixed placement would require every queen in the center column, which violates column uniqueness. Thus solutions occur in pairs. Independent known totals also catch an implementation that always returns zero.

[Run the example family](PropertyTest.java) with the daily test runner.
