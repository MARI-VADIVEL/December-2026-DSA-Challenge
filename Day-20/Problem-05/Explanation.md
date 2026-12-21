# Minimum Obstacle Removal to Reach Corner

## First approach

Heap-based Dijkstra handles these weights in O(RC log(RC)) time and O(RC) space.

## Algorithm and correctness

Relax each four-neighbor step using the cost of the entered cell. Push a zero-cost improvement to the front and a unit-cost improvement to the back. Live entries are processed in nondecreasing distance: from cost d an edge proposes only d or d+1. Skip obsolete entries. The first live target popped has optimal cost.

## Dry run

Start at cost 0. Entering the top-middle cell proposes 1 at the back. Moving down costs 0, then down and twice right still costs 0. The destination is popped before a cost-1 move is needed.

## Complexity

O(RC) time and O(RC) auxiliary space.

## Interview rehearsal

Explain the deque as a priority queue specialized to two consecutive distance values.

**Common mistake** · Counting moves instead of entered obstacles optimizes a different objective.
