# Heap practice

Budget 150 minutes. Trace #703 on [4,1,7,3] with k = 2. Compare its root with the smallest released seat in #1845. Use #1642 as the 30-minute mock. Before coding, explain why transferring a ladder to a larger rise can only save bricks. Finish with sorted pair streams and median maintenance.

## December 17 review

- [#703 Kth Largest Element in a Stream](https://leetcode.com/submissions/detail/2218793040/)
- [#1845 Seat Reservation Manager](https://leetcode.com/submissions/detail/2218795437/)
- [#1642 Furthest Building You Can Reach](https://leetcode.com/submissions/detail/2218922367/)

## Interview revision

For rises of 2 and 7 with one ladder, moving the ladder from 2 to 7 reduces the brick cost from 7 to 2. This exchange explains why the heap in #1642 keeps the largest climbs.

On December 18, trace a graph with edges A–B, A–C, B–D and C–D. Mark each vertex when adding it to the BFS queue, then compare the visit order with DFS using alphabetical neighbors.
