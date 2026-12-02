# 2147. Number of Ways to Divide a Long Corridor

[LeetCode](https://leetcode.com/problems/number-of-ways-to-divide-a-long-corridor/) · Hard · 45 minutes · Count choices between seat pairs

Split a corridor into sections, each containing exactly two seats. Count the possible divider layouts modulo 1000000007.

**Constraints** · 1–100000 characters. S denotes a seat and P a plant. Dividers go between neighboring positions.

**Example** · `"SSPPSS"` → `3`

<details><summary>Hint 1</summary>

Count seats first: which totals are impossible?

</details>

<details><summary>Hint 2</summary>

Between the second seat of one section and the first of the next, how many cuts can you make?

</details>

After your attempt: [Explanation](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
