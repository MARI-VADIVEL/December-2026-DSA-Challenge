# 1011. Capacity To Ship Packages Within D Days

[Open on LeetCode](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/) · Medium · 30 minutes · Binary search on shipping capacity

Ship all packages in their given order in at most days days. Each day has the same weight limit. Find the smallest possible limit.

**Input limits** · 1 ≤ days ≤ number of packages ≤ 50000. Weights range from 1 to 500.

**Example** · weights=[3,2,2,4], days=2 → 6

<details><summary>Hint 1</summary>

What is the smallest capacity that could hold the heaviest item?

</details>

<details><summary>Hint 2</summary>

For a proposed capacity fill each day as much as possible. Count the days needed.

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
