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
