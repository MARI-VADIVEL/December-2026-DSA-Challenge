# Path with Maximum Gold

## Baseline

Copying a visited grid for every branch prevents revisits but adds O(rows·cols) copy work per search node. A single mutable mark suffices.

## Algorithm and correctness

At entry the blocked cells are precisely obstacles and ancestors on this path. Mark the current cell, try all four neighbors and take the best single continuation. A blocked neighbor contributes zero. Restoration lets another branch or start reuse the cell.

## Dry run

Start at 9, then take 8. The legal continuations from 8 have values 5, 6 or 7. Keep 7, giving 9+8+7=24. Starting at any other endpoint cannot exceed this pair of the two largest arms.

## Complexity

For G positive cells, O(rows·cols + G·3^G) time: after the first move the predecessor is blocked. O(G) auxiliary stack space.

## Interview revision

Explain why the same cell can have different answers depending on the path that reached it.

**Common mistake**　Adding the best two outgoing paths creates a fork. Caching by cell alone ignores the visited set.

## Interview check — gold path restoration

A grid with rows [1,2] and [0,3] has a path worth 6. Transposing it gives the same path with horizontal and vertical steps exchanged.

Transposition preserves every legal path. Scaling all positive cells scales every path total. Restoring visited cells is necessary when exploring another starting point or reusing the same grid.

[Run the example family](PropertyTest.java) with the daily test runner.
