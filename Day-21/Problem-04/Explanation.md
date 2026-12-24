# Minimum Number of Arrows to Burst Balloons

Sort by right endpoint and shoot at the earliest endpoint not already covered.

## Dry run
[[10,16],[2,8],[1,6],[7,12]]: shoot at 6 and 12, answer 2.

## Complexity
O(n log n) time, O(n) worst-case sorting auxiliary space.

## Exchange proof

Choose an uncovered interval with the smallest right endpoint `r`. Every feasible set of arrows includes some arrow x inside this interval. Move x to r. Any still-uncovered interval containing x has a right endpoint at least r and a left endpoint no greater than x, so it also contains r. This replacement cannot lose a hit. Remove all covered intervals and repeat.

Intervals are closed: [1,2] and [2,3] share an arrow at 2. Start a new group only when the next left endpoint is strictly greater than the current arrow coordinate.

The implementation compares endpoints with Integer.compare rather than subtraction, which would overflow near integer limits.
