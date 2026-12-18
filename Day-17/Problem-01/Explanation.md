# Island Perimeter

## First approach

A direct method checks all four neighbors for every land cell. It takes O(rows × cols) time and O(1) space.

## Algorithm and correctness

Add four for each land cell. Subtract two for its land neighbors above and to the left. Every shared side has exactly one later endpoint in row-major order.

## Dry run

The first cell contributes 4. The cell to its right contributes 4 − 2. The cell below contributes another 2. Water contributes 0, giving 8.

## Complexity

O(rows × cols) time and O(1) auxiliary space.

## Interview rehearsal

Explain why two boundary edges disappear when two squares meet.

**Common mistake** · Subtracting for all four directions double-counts each shared side.
