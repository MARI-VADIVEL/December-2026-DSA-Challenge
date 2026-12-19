# Find Eventual Safe States

## First approach

For each start, run a fresh DFS with active-path cycle detection and per-search memoization. O(V(V+E)) time and O(V) extra space.

## Algorithm and correctness

Build reverse edges. Start with terminal nodes and decrement a predecessor’s unresolved count whenever one of its successors becomes safe. Reaching zero proves all its exits are safe. Every remaining vertex has a remaining successor, so a walk can continue until a cycle repeats.

## Dry run

Vertex 2 starts safe. Removing it lowers vertex 0 from two exits to one. The self-loop at 1 keeps both 1 and 0 outside the result. Scanning in numeric order returns [2].

## Complexity

O(V+E) time and O(V+E) auxiliary space. E counts edges and V counts vertices.

## Interview rehearsal

Why does this problem require all paths to stop, even if some path reaches a terminal?

**Common mistake** · A queue’s discovery order need not be sorted. Scan the finished degree array for the answer.
