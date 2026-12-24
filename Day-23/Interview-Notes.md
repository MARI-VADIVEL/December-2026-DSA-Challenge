# Interview notes

Record the invariant or recurrence, explain correctness, give time and space costs, and describe one boundary case.

## Two-dimensional DP revision

- State: say what dp[i][j] represents before writing a transition. For grid problems the indices often describe a cell; for sequence comparison they often describe two prefix lengths.
- Base cases: define the starting cell or empty prefixes. For blocked cells, give zero paths or treat the state as unreachable, depending on the problem.
- Dependencies: list the states needed for a transition, then choose a loop order that computes them first.
- Rolling arrays: if each state needs only the previous row and the current row's earlier columns, two rows suffice. For a diagonal dependency, preserve the previous diagonal before overwriting a one-row array.
- Complexity: rows times columns is the usual state count; multiply by the work per transition. Full-table space is rows times columns, and rolling storage can reduce it to one dimension when reconstruction is unnecessary.

## Revision exercise

Draw a 3-by-3 grid with a blocked center cell. Count routes from the top-left to bottom-right that move only right or down, filling cells in row-major order. Then explain why a blocked starting cell has zero routes. This is a concept-only trace.

For subsequence alignment, sketch a table for prefixes of "ab" and "ba". Explain why the empty prefix needs its own boundary row or column and why a diagonal dependency represents matching both final characters.
