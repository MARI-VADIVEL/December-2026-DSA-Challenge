# 1074. Number of Submatrices That Sum to Target

[Practice on LeetCode](https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/) · Hard · 45 minutes

**Pattern** · Compress matrix bands into target-sum ranges

Count nonempty axis-aligned submatrices whose entries sum to target. Rectangles in different positions count separately.

**Input limits** · 1–100 rows and columns. Entries range from −1000 to 1000 and |target| ≤ 10⁸.

**Example** · matrix=[[1,-1],[0,1]], target=0 → 3

<details><summary>Hint 1</summary>

Fix the top and bottom rows. Sum each column between them.

</details>

<details><summary>Hint 2</summary>

Count target-sum subarrays of that compressed line using frequencies of earlier prefixes. Pair boundaries on the shorter dimension.

</details>

After your attempt: [Algorithm and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
