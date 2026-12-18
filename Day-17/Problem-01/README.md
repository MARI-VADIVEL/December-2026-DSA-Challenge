# #463 Island Perimeter

[Easy · LeetCode](https://leetcode.com/problems/island-perimeter/) · Grid boundaries · 15 minutes

Count the unit edges where the island touches water or the outside of the grid.

**Constraints**  A rectangular binary grid has 1–100 rows and columns, one connected island and no lakes. Neighbors share a side.

**Example**  `[[1,1],[1,0]] → 8`

<details><summary>Hint 1</summary>

Start with four edges per land cell.

</details>

<details><summary>Hint 2</summary>

Each shared side removes two edges.

</details>

<details><summary>Hint 3</summary>

Inspect only the top and left neighbors to count each shared side once.

</details>

**After your attempt** · [Walkthrough](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Tests](TestCases.md)
