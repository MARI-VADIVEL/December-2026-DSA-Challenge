# Union Find · December 20

Start with a connectivity query, then reuse the join result to detect a cycle and count components. Move from integer vertices to equality classes before tackling two travelers with separate connectivity requirements. Budget 150 minutes. Run `sh Day-19/run_tests.sh` from the repository root.

## December 20 review

LeetCode confirmed all five assignments (one Easy, three Medium and one Hard).

- [#1971 Find if Path Exists in Graph](https://leetcode.com/submissions/detail/2221093578/)
- [#684 Redundant Connection](https://leetcode.com/submissions/detail/2221102222/)
- [#1319 Number of Operations to Make Network Connected](https://leetcode.com/submissions/detail/2221109660/)
- [#990 Satisfiability of Equality Equations](https://leetcode.com/submissions/detail/2221124228/)
- [#1579 Remove Max Number of Edges to Keep Graph Fully Traversable](https://leetcode.com/submissions/detail/2221136037/)

## Interview revision

In #684 a failed join identifies the cycle-closing edge. In #1319 that same event identifies a cable available to reconnect components. Explain what the join result proves before choosing what to count.

For December 21, trace a triangle with A–B costing 8, A–C costing 2 and C–B costing 3. Compare the one-edge BFS route from A to B with the minimum-cost route that Dijkstra finds.
