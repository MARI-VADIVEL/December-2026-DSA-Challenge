# Keys and Rooms

## First approach

Repeatedly scan accessible rooms until no more rooms open. Up to V passes cost O(V(V+E)) time and O(V) space.

## Algorithm and correctness

Visit room zero using an explicit stack. Keys in each popped room discover exactly its outgoing neighbors. Once the stack empties, every room reachable from zero has been counted.

## Dry run

Pop 0 and discover 1. Pop 1 and skip the key to 0, then discover 2. Pop 2. The count equals 3.

## Complexity

O(V+E) time and O(V) auxiliary space.

## Interview rehearsal

Explain why reachability from a fixed start differs from connectivity after ignoring edge direction.

**Common mistake** · Mark on discovery so a cycle cannot add duplicate rooms.

## Interview check — room reachability after a cut

For 0→1→2→3, deleting 1→2 strands the last two rooms. A key to 2 in room 0 restores access.

In a directed chain every forward link is essential. A shortcut to the first unreachable room repairs the cut because all later links remain intact.

[Executable checks](PropertyTest.java) are included in the daily test runner.
