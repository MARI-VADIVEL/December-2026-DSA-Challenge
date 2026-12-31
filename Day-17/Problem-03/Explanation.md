# Number of Provinces

## First approach

Transitive closure determines connectivity for every pair in O(n³) time and O(n²) extra space on a copy.

## Algorithm and correctness

Start one iterative DFS for each unseen seed. It marks exactly the cities reachable from that seed. A later unseen seed therefore starts a different province.

## Dry run

Seed 0 discovers city 1. Skip 1 in the outer loop. City 2 starts the second DFS. Return 2.

## Complexity

O(n²) time and O(n) auxiliary space.

## Interview rehearsal

Mention that even a sparse matrix requires scanning a full row per visited city.

**Common mistake** · The diagonal records self-connectivity and does not identify separate provinces.

## Interview check — province bridge counts

Four isolated cities have four provinces. Connecting successive cities reduces the total to three, two and one.

Each new edge joins a new city to an existing component. Closing the final cycle adds no connectivity. This separates counting successful joins from counting edges.

[Executable checks](PropertyTest.java) are included in the daily test runner.
