# Furthest Building You Can Reach

## Baseline

Try both feasible payments at every rise and return the furthest branch. This takes O(2^n) time and O(n) stack space in the worst case.

## Interview explanation and correctness

For a fixed prefix, assigning ladders to the largest rises minimizes the total brick cost. The min-heap keeps those rises. When it grows beyond the ladder count, charge its smallest rise to bricks. The first unaffordable prefix is impossible under any allocation.

## Dry run

The first rise of 5 gets the ladder. On the rise of 3, spend 3 bricks and keep the ladder on 5. On the next rise of 5 another 5 bricks would be needed. Only 2 remain, so stop at index 4.

## Complexity

O(n log(L+2)) time and O(min(n,L+1)) heap space for L ladders.

## Common mistake

Return the index before the failed jump. A brick balance of exactly zero still permits that jump.

## Interview check — ladder allocation under scaling

For heights [1,4,5,10], four bricks pay 3 and 1 while a ladder covers 5. Doubling heights and bricks preserves the route.

Every fixed ladder assignment scales its brick cost by the same positive factor. An extra ladder cannot shrink the set of reachable buildings.

[Executable checks](PropertyTest.java) are included in the daily test runner.
