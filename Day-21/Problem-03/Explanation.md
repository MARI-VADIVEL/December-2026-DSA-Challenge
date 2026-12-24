# Jump Game II

Treat reachable ranges as BFS layers; increment jumps only at the current layer boundary.

## Dry run
[2,3,1,1,4]: at i=0 end becomes 2, jumps=1; at i=2 end becomes 4, jumps=2.

## Complexity
O(n) time, O(1) space.

## Layer invariant

`end` is the largest index reachable using the current number of jumps. While scanning all indices in that layer, `far` collects the largest index reachable in one more jump. When the scan reaches `end`, the current layer is exhausted and the next jump is necessary unless the destination has already been reached. Incrementing exactly at this boundary matches breadth-first shortest-path layers.

For [2,3,1,1,4], index 0 gives the first layer ending at 2. Indices 1 and 2 can extend the next layer to 4. Two jumps suffice, and one cannot reach index 4.

The problem guarantees a reachable last index. The independent BFS check skips unreachable arrays rather than imposing an extra contract on the reference.
