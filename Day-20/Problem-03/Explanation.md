# Rotting Oranges

## First approach

Repeatedly scan a snapshot of the entire grid and age its fresh neighbors. Up to RC rounds cost O((RC)²) time and O(RC) space.

## Algorithm and correctness

Seed BFS with every rotten orange. Queue layers encode the minimum distance to any source through orange cells. Decrement the fresh count at discovery and mark in the input grid. Stop when the count reaches zero or the frontier disappears.

## Dry run

At minute 0, both ends are rotten. At minute 1 their adjacent cells rot. At minute 2 the middle cell rots, with only one discovery even though both fronts reach it.

## Complexity

O(RC) time and O(RC) auxiliary space.

## Interview rehearsal

Why would separate BFS runs repeat work, and why must the frontier size be fixed each minute?

**Common mistake** · Incrementing time for a final empty wave adds one extra minute.
