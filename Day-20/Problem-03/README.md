# #994 Rotting Oranges

[Medium · LeetCode](https://leetcode.com/problems/rotting-oranges/) · Multi-source BFS · 30 minutes

Each minute, fresh oranges next to rotten ones rot simultaneously. Return the time until every orange has rotted, or −1 if that cannot happen.

**Constraints**  1–10 rows and columns. Cells are 0 for empty, 1 for fresh and 2 for rotten. Only shared sides count.

**Example**  `[[2,1,1,1,2]] → 2`

<details><summary>Hint 1</summary>

Where does the infection start at minute zero?

</details>

<details><summary>Hint 2</summary>

Put every initial rotten orange in the same queue.

</details>

<details><summary>Hint 3</summary>

Process only the current layer before advancing the clock.

</details>

After your attempt · [Explanation](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
