# 2574. Left and Right Sum Differences

[Practice on LeetCode](https://leetcode.com/problems/left-and-right-sum-differences/) · Easy · 15 minutes

**Pattern** · Left and right running sums

For each position return the absolute difference between the sums strictly to its left and strictly to its right. An empty side sums to zero.

**Input limits** · 1–1000 values, each between 1 and 100000.

**Example** · [2,5,3] → [8,1,7]

<details><summary>Hint 1</summary>

Which two sums are needed before writing one answer?

</details>

<details><summary>Hint 2</summary>

Start right at the total. Remove the current value from right before comparing, then add it to left.

</details>

After your attempt: [Algorithm and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
