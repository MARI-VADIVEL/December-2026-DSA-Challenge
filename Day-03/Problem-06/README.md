# 1574. Shortest Subarray to be Removed to Make Array Sorted

[LeetCode](https://leetcode.com/problems/shortest-subarray-to-be-removed-to-make-array-sorted/) · Medium · 30 minutes · Join sorted prefix and suffix

Remove one contiguous block, possibly empty, to leave a non-decreasing array. Minimize the removed length.

**Constraints** · 1–100000 elements, each between 0 and 1000000000.

**Example** · [1,3,5,2,4] → 2

<details><summary>Hint 1</summary>

A valid removal keeps a sorted prefix and a sorted suffix.

</details>

<details><summary>Hint 2</summary>

For each possible prefix end, find the earliest compatible suffix start.

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
