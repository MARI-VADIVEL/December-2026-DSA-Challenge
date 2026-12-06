# 2270. Number of Ways to Split Array

[Practice on LeetCode](https://leetcode.com/problems/number-of-ways-to-split-array/) · Medium · 30 minutes

**Pattern** · Compare prefix and suffix totals

Count cuts that split the array into two nonempty parts with left sum at least right sum.

**Input limits** · 2–100000 elements between −100000 and 100000.

**Example** · [4,-2,2] → 2

<details><summary>Hint 1</summary>

Compute the total once.

</details>

<details><summary>Hint 2</summary>

After adding nums[i] to left, the right sum equals total minus left. Which index is the final legal cut?

</details>

After your attempt: [Algorithm and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
