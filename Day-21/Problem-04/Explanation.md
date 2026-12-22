# Minimum Number of Arrows to Burst Balloons

Sort by right endpoint and shoot at the earliest endpoint not already covered.

## Dry run
[[10,16],[2,8],[1,6],[7,12]]: shoot at 6 and 12, answer 2.

## Complexity
O(n log n) time, O(n) worst-case sorting auxiliary space.
