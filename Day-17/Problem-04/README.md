# #785 Is Graph Bipartite?

[Medium · LeetCode](https://leetcode.com/problems/is-graph-bipartite/) · Two-color BFS · 30 minutes

Decide whether each edge can connect vertices from opposite groups.

**Constraints**  An undirected adjacency list has 1–100 vertices, no self-loops and no repeated edges. Components can be disconnected.

**Example**  `[[1,2],[0,2],[0,1]] → false`

<details><summary>Hint 1</summary>

Neighbors must have opposite colors.

</details>

<details><summary>Hint 2</summary>

Start a fresh bfs for each uncolored component.

</details>

<details><summary>Hint 3</summary>

An edge joining equal colors disproves the assignment.

</details>

**After your attempt** · [Walkthrough](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Tests](TestCases.md)
