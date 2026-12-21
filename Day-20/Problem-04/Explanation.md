# Network Delay Time

## First approach

Bellman–Ford repeatedly relaxes every edge, using O(VE) time and O(V) extra space over the edge list.

## Algorithm and correctness

Use an adjacency list and a min-heap. When the smallest current distance is removed, any alternative through a later node costs at least as much because all delays are nonnegative. The last arrival time is the maximum shortest distance.

## Dry run

From 1 record 2 at time 8 and 3 at 2. Pop 3, improve node 2 to time 5, then pop 2. Ignore its obsolete entry at 8. The largest arrival is 5.

## Complexity

O(V + E log(E+1)) time and O(V+E) auxiliary space.

## Interview rehearsal

Explain why the maximum of the earliest arrival times answers a broadcast question.

**Common mistake** · Treating an edge as bidirectional can make an unreachable node appear reachable.
