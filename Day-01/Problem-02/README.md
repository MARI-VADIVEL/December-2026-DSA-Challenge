# 2441. Largest Positive Integer That Exists With Its Negative

[Open on LeetCode](https://leetcode.com/problems/largest-positive-integer-that-exists-with-its-negative/) · Easy · 15 minutes

**Pattern** · Opposite-value lookup

Find the largest positive magnitude whose positive and negative forms both occur. Return -1 if none qualifies.

**Input limits** · 1–1000 entries; nonzero values range from -1000 to 1000.

**Example** · `[-8, 3, 8, -3] → 8`

<details><summary>Hint 1</summary>

How would you check for a partner in constant time?

</details>

<details><summary>Hint 2</summary>

When you see x, check for -x among earlier values.

</details>

After your attempt: [Explanation](Explanation.md) · [Java reference](Solution.java) · [Tests](TestCases.md)
