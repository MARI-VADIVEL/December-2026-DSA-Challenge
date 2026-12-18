# Graph traversal · December 18

Work from local grid boundaries to directed reachability, component counting and coloring. Finish with shortest walks that may revisit a vertex. The five suggested timeboxes total 150 minutes.

Run the examples first, then try the edge cases with `sh Day-17/run_tests.sh` from the repository root.

## December 18 review

All five graph exercises earned challenge credit. LeetCode accepted one Easy, three Medium and one Hard.

- [#463 Island Perimeter](https://leetcode.com/submissions/detail/2219670643/)
- [#841 Keys and Rooms](https://leetcode.com/submissions/detail/2219685142/)
- [#547 Number of Provinces](https://leetcode.com/submissions/detail/2219876084/)
- [#785 Is Graph Bipartite?](https://leetcode.com/submissions/detail/2219876439/)
- [#847 Shortest Path Visiting All Nodes](https://leetcode.com/submissions/detail/2219876741/)

## Interview revision

On a star graph, returning to the center after visiting a new leaf changes the visited set. In #847, explain why BFS can discard a repeated (vertex, visited set) pair and still find the shortest walk.

For December 19, trace Kahn’s algorithm twice: first on A → C ← B, then after adding C → A. Explain what a positive remaining indegree tells you when the queue empties.
