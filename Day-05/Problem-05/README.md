# 525. Contiguous Array

[Practice on LeetCode](https://leetcode.com/problems/contiguous-array/) · Medium · 30 minutes

**Pattern** · Earliest index of a repeated balance

Find the greatest length of a contiguous binary subarray with equally many zeros and ones. Return zero if there is no such nonempty range.

**Input limits** · 1–100000 values, each 0 or 1.

**Example** · [0,0,1,0,1] → 4

<details><summary>Hint 1</summary>

Represent a zero as −1 and a one as +1.

</details>

<details><summary>Hint 2</summary>

Two equal prefix balances enclose a balanced range. Which occurrence yields the longest range?

</details>

After your attempt: [Algorithm and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
