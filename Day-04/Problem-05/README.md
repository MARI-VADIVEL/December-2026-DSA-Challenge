# 2958. Length of Longest Subarray With at Most K Frequency

[Open on LeetCode](https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/) · Medium · 30 minutes · Shrink on a frequency violation

Return the longest contiguous block in which every value appears at most k times.

**Constraints** · 1 ≤ k ≤ n ≤ 100000. Values range from 1 to 10⁹.

**Example** · nums = [1,2,1,1,3], k = 2 → 4

<details><summary>Hint 1</summary>

When one value enters a valid window, which frequency can exceed k?

</details>

<details><summary>Hint 2</summary>

Move left until that value is legal, then score the remaining length.

</details>

After your attempt: [Algorithm and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
