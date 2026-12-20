# #684 Redundant Connection

[Medium · LeetCode](https://leetcode.com/problems/redundant-connection/) · Detect a redundant edge · 30 minutes

A tree received one extra edge. Remove an edge to restore a tree, picking the last valid edge in input order.

**Constraints**  3–1000 vertices numbered 1 through n. Exactly n distinct undirected edges form a connected graph.

**Example**  `[[1,2],[3,4],[2,3],[1,4]] → [1,4]`

<details><summary>Hint 1</summary>

What happens when you join vertices already connected?

</details>

<details><summary>Hint 2</summary>

Process edges in their original order.

</details>

<details><summary>Hint 3</summary>

Return the edge whose endpoints already have a path.

</details>

After your attempt · [Explanation](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
