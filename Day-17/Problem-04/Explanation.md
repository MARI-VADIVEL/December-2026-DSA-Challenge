# Is Graph Bipartite?

## First approach

Try all two-group partitions and check each edge, using O(2^V × (V+E)) time and O(V) space.

## Algorithm and correctness

Give each unseen seed color 1. BFS forces each uncolored neighbor to the opposite sign. An equal-color edge contradicts that constraint. If every edge passes, the coloring itself is a witness.

## Dry run

Seed 0 is positive. Both 1 and 2 become negative. Processing 1 finds an edge to negative vertex 2, so return false.

## Complexity

O(V+E) time and O(V) auxiliary space.

## Interview rehearsal

Explain why changing the starting color of a component cannot repair an odd cycle.

**Common mistake** · A single BFS from vertex zero can miss a triangle elsewhere.
