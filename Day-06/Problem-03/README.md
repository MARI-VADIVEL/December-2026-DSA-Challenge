# 74. Search a 2D Matrix

[Open on LeetCode](https://leetcode.com/problems/search-a-2d-matrix/) · Medium · 30 minutes · Search a matrix by flat index

Return whether target occurs in a matrix. Each row is sorted and each new row starts above the previous row’s final value.

**Input limits** · 1–100 rows and columns. Entries and target range from −10000 to 10000.

**Example** · matrix=[[1,4,8],[12,16,20]], target=12 → true

<details><summary>Hint 1</summary>

Imagine reading the rows as one sorted array.

</details>

<details><summary>Hint 2</summary>

Use division and remainder by the number of columns to address the midpoint.

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
