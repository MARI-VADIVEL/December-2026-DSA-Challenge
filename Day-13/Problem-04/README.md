# #1219 Path with Maximum Gold

[Medium · LeetCode](https://leetcode.com/problems/path-with-maximum-gold/) · Mark and restore grid cells · 30 minutes

Collect the largest sum along one path of positive cells. Start and stop anywhere, move horizontally or vertically, and visit each cell at most once.

**Example**　[[0,6,0],[5,8,7],[0,9,0]] → 24 via 9 → 8 → 7.

**Constraints**　1–15 rows and columns. Values 0–100. At most 25 cells contain gold.

## Hints

<details><summary>Hint 1</summary>

Any positive cell can be the start.

</details>

<details><summary>Hint 2</summary>

What must a deeper call know about the current path?

</details>

<details><summary>Hint 3</summary>

Temporarily use zero to mark a visited cell. Restore its original value before returning.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
