# Topological sorting · December 19

Start by spotting missing outgoing and incoming edges in #1436 and #1557. In #207 and #802, write down what a degree of zero proves before choosing the queue. Finish by propagating course times in #2050. Suggested total practice time is 150 minutes.

Run `sh Day-18/run_tests.sh` from the repository root to execute the examples, independent checks and maximum-size cases.

## December 19 review

Confirmed LeetCode submissions

- [#1436 Destination City](https://leetcode.com/submissions/detail/2220233679/)
- [#1557 Minimum Number of Vertices to Reach All Nodes](https://leetcode.com/submissions/detail/2220481517/)

## Interview revision

For the DAG A → C ← B, both A and B must be chosen as starting vertices. Each has zero indegree, so neither can be reached from another vertex. C is reachable from either source.

For December 20, treat the same two edges as undirected. Trace union(A,C) and union(B,C), then explain why all three vertices now share one representative even though the directed graph needed two starting vertices.
