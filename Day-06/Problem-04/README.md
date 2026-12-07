# 540. Single Element in a Sorted Array

[Open on LeetCode](https://leetcode.com/problems/single-element-in-a-sorted-array/) · Medium · 30 minutes · Locate a break in pair alignment

A sorted array contains pairs of equal values and one value appearing once. Return that single value.

**Input limits** · Odd length from 1 to 100000. Values range from 0 to 100000. Each other value occurs exactly twice.

**Example** · [1,1,3,4,4,8,8] → 3

<details><summary>Hint 1</summary>

Before the singleton, what is the parity of each pair’s starting index?

</details>

<details><summary>Hint 2</summary>

Move the midpoint to an even index. Compare it with its right neighbor.

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
