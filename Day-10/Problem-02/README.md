# 962. Maximum Width Ramp

Medium · Decreasing prefix minima · 30 minutes · [LeetCode](https://leetcode.com/problems/maximum-width-ramp/)

Maximize j−i over i<j with nums[i] ≤ nums[j]. Return zero when no such pair exists.

**Constraints** — 2–50,000 elements in the range 0–50,000.

**Example** — [8,3,6,2,4] → 3

## Progressive hints

<details><summary>Hint 1</summary>

Could a later left endpoint with a higher value ever improve the width?

</details>

<details><summary>Hint 2</summary>

Store the first index of each new prefix minimum.

</details>

<details><summary>Hint 3</summary>

Visit right endpoints from the end so the first match is widest.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Walkthrough](Explanation.md) · [Test cases](TestCases.md)
