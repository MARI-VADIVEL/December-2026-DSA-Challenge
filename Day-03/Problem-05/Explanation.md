# Move Pieces to Obtain a String

## Starting approach

A search over boards connected by legal moves can visit exponentially many states.

## Algorithm and interview explanation

Skip blanks independently in both strings. Matched pieces must have the same type. Reject L moving right or R moving left. These checks suffice: move L pieces left in their original order, then move R pieces right in reverse order. This leaves each destination reachable without crossing a piece.

## Dry run

The L is at 1 in start and 0 in target. Left movement is legal. Both R pieces are at 3. Both scans finish together, so the transformation is possible.

## Complexity

O(n) time and O(1) extra space.

## Common mistake

Matching the order alone misses illegal movement directions.
