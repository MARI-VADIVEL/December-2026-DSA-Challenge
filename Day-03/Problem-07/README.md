# 1537. Get the Maximum Score

[LeetCode](https://leetcode.com/problems/get-the-maximum-score/) · Hard · 45 minutes · Merge sorted paths at common values

Start at the beginning of either strictly increasing array. Move forward and optionally switch arrays at common values. Count each visited value once and return the maximum score modulo 1000000007.

**Constraints** · Each array has 1–100000 entries. Values range from 1 to 10000000. Each array is strictly increasing.

**Example** · [2,4,8,10], [1,4,7,10] → 24

<details><summary>Hint 1</summary>

Between two common values, how many possible routes are there?

</details>

<details><summary>Hint 2</summary>

At a common value, both routes can continue from the larger accumulated score.

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
