# #1091 Shortest Path in Binary Matrix

[Medium · LeetCode](https://leetcode.com/problems/shortest-path-in-binary-matrix/) · Eight-direction BFS · 30 minutes

Find the shortest clear path from the upper-left to the lower-right of a square binary grid. Moves may include diagonals. Count cells in the path or return −1.

**Constraints**  1–100 rows and columns. Zero means clear, one means blocked.

**Example**  `[[0,1,1],[0,0,1],[1,0,0]] → 3`

<details><summary>Hint 1</summary>

Check both endpoints before searching.

</details>

<details><summary>Hint 2</summary>

All legal moves have equal cost.

</details>

<details><summary>Hint 3</summary>

Start the first BFS layer at length one and mark each cell when enqueuing it.

</details>

After your attempt · [Explanation](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
