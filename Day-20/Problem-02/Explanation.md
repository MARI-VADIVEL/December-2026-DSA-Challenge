# Shortest Path in Binary Matrix

## First approach

Enumerating simple paths with backtracking costs up to O(8^(n²)) time and O(n²) space.

## Algorithm and correctness

Process the grid one distance layer at a time. Every neighbor discovered from layer L has a path of length L+1. A shorter path would already have discovered it. The reference marks discovered cells in the input grid.

## Dry run

Layer 1 contains (0,0). Layer 2 includes (1,0) and (1,1). From (1,1) reach (2,2) in layer 3.

## Complexity

O(n²) time and O(n²) for the queue auxiliary space.

## Interview rehearsal

How does counting cells change the answer on a one-cell grid?

**Common mistake** · A four-direction search misses legal diagonals.
