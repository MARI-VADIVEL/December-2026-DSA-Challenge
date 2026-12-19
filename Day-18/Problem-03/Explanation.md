# Course Schedule

## First approach

Repeatedly scan unfinished courses and their prerequisite lists to find a ready course. With as many as V rounds, O(V(V+E)) time and O(V+E) space suffice.

## Algorithm and correctness

Store edges prerequisite → dependent. Queue every course with zero remaining prerequisites. Removing one course discharges exactly its outgoing requirements. If vertices remain after the queue empties, follow remaining prerequisites backwards to reach a cycle.

## Dry run

Indegrees are [0,2,1]. Pop 0 and reduce course 1 to one prerequisite. Neither 1 nor 2 is ready. Only one of three courses was removed.

## Complexity

O(V+E) time and O(V+E) auxiliary space. E counts edges and V counts vertices.

## Interview rehearsal

Explain why removing all vertices is equivalent to having a valid order.

**Common mistake** · Starting with only course zero misses independent components.
