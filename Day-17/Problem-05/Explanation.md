# Shortest Path Visiting All Nodes

## First approach

Enumerate walks from every start up to length 2(n−1), the length of a spanning-tree round trip. With maximum degree d, branching costs O(n × (2n) × max(1,d)^(2n−2)) time and O(n) recursion space when carrying a bitmask.

## Algorithm and correctness

A state stores the endpoint and visited set. An edge moves the endpoint and sets a bit. All starts enter at distance zero. BFS explores in increasing walk length, and equal states have identical options for the remaining walk.

## Dry run

Start at leaf 1 with mask 0010. Visit 0 → 0011, 2 → 0111, return to 0 → 0111, then visit 3 → 1111. Three steps cannot cover three leaves because the center must be revisited.

## Complexity

O((V+E) × 2^V) time and O(V × 2^V) auxiliary space.

## Interview rehearsal

Explain why a second visit to the center can be essential and which two pieces of state determine future choices.

**Common mistake** · Using a single visited flag per vertex prunes walks that have collected different sets.

## Interview check — star graph revisit costs

A star with four leaves needs six moves. Start at one leaf, cross the center to each remaining leaf, and finish at the last one.

Every pair of consecutive distinct leaves requires at least two edges. Starting at a leaf attains twice the number of remaining leaves. A visited flag per vertex would incorrectly prevent center revisits.

[Executable checks](PropertyTest.java) are included in the daily test runner.
