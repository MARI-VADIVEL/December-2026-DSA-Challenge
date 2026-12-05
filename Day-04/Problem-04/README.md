# 2461. Maximum Sum of Distinct Subarrays With Length K

[Open on LeetCode](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/) · Medium · 30 minutes · Fixed window with distinct values

Among length-k subarrays containing k different values, return the largest sum. Return zero if none qualify.

**Constraints** · 1 ≤ k ≤ n ≤ 100000. Each element is between 1 and 100000.

**Example** · nums = [4,4,2,3], k = 3 → 9

<details><summary>Hint 1</summary>

What information does a set lose when only one copy of a repeated value leaves?

</details>

<details><summary>Hint 2</summary>

Maintain frequencies and remove a key when its last copy leaves.

</details>

After your attempt: [Algorithm and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
