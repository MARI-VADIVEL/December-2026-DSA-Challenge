# 1855. Maximum Distance Between a Pair of Values

[LeetCode](https://leetcode.com/problems/maximum-distance-between-a-pair-of-values/) · Medium · 30 minutes · Monotone index scan

In two non-increasing arrays a and b, maximize j−i subject to i≤j and a[i]≤b[j]. Return zero if no valid pair exists.

**Constraints** · Each array has 1–100000 entries. Values are 1–100000.

**Example** · a=[8,4,2], b=[9,5,5,3] → 1

<details><summary>Hint 1</summary>

Fix a right index j. Which valid left index gives the greatest distance?

</details>

<details><summary>Hint 2</summary>

If a[i] is too large now, can it fit any later b value?

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
