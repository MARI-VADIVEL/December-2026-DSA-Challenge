# 2302. Count Subarrays With Score Less Than K

[Open on LeetCode](https://leetcode.com/problems/count-subarrays-with-score-less-than-k/) · Hard · 45 minutes · Count windows below a score

A subarray scores its sum times its length. Count all nonempty contiguous subarrays with score strictly below k.

**Constraints** · 1 ≤ n ≤ 100000, 1 ≤ nums[i] ≤ 100000, and 1 ≤ k ≤ 10¹⁵.

**Example** · nums = [2,1,3], k = 8 → 4

<details><summary>Hint 1</summary>

For a fixed end, what happens to score when a positive element is removed?

</details>

<details><summary>Hint 2</summary>

After shrinking to the earliest valid start, count every suffix of the valid window.

</details>

After your attempt: [Algorithm and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
