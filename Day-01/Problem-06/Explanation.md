# Find the Number of Distinct Colors Among the Balls

## Starting approach

Rebuild the set of active colors after every query in O(q²).

## Optimized approach

Replace the ball's color, decrement its previous color count if present and erase a zero count. Increment the new count. The number of map entries is now the answer.

## Dry run

limit=4, queries=[[1,7],[2,7],[1,8],[2,8]]: active counts go {7:1}, {7:2}, {7:1,8:1}, {8:2}. Return [1,1,2,1].

## Complexity

O(q) expected time, O(q) auxiliary space plus O(q) output.

## Interview explanation

Only the old and new colors can change membership after one repaint. Sparse maps handle very large labels.

## Common mistake

Remove colors whose count reaches zero; test repainting with the same color.

## Trace exercise

The last repaint preserves the count.

| update | active color counts | distinct |
|---|---|---|
| ball 0 → 4 | 4:1 | 1 |
| ball 1 → 5 | 4:1, 5:1 | 2 |
| ball 0 → 5 | 5:2 | 1 |
| ball 1 → 5 | 5:2 | 1 |
