# #847 Shortest Path Visiting All Nodes

[Hard · LeetCode](https://leetcode.com/problems/shortest-path-visiting-all-nodes/) · Multi-source BFS with a visited mask · 45 minutes

Find the fewest edge traversals needed to visit every vertex. Start and finish anywhere and revisit vertices as needed.

**Constraints**  The graph is connected and undirected with 1–12 vertices. Each neighbor list contains valid vertex indices.

**Example**  `[[1,2,3],[0],[0],[0]] → 4`

<details><summary>Hint 1</summary>

Position alone does not describe progress.

</details>

<details><summary>Hint 2</summary>

Represent visited vertices as bits.

</details>

<details><summary>Hint 3</summary>

Seed bfs with every singleton and stop at the first full mask.

</details>

**After your attempt** · [Walkthrough](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Tests](TestCases.md)
