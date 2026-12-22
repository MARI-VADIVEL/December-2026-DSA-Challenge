# Jump Game II

Treat reachable ranges as BFS layers; increment jumps only at the current layer boundary.

## Dry run
[2,3,1,1,4]: at i=0 end becomes 2, jumps=1; at i=2 end becomes 4, jumps=2.

## Complexity
O(n) time, O(1) space.
