# 1438. Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit

Medium · Variable window with min/max deques · 30 minutes · [LeetCode](https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/)

Find the longest contiguous interval in which every pair of values differs by at most limit.

**Constraints** — 1–100,000 values from 1 to 10⁹. Limit ranges from 0 to 10⁹.

**Example** — [4,2,2,5], limit=2 → 3

## Progressive hints

<details><summary>Hint 1</summary>

Which two values determine the worst difference?

</details>

<details><summary>Hint 2</summary>

Keep one deque per extreme.

</details>

<details><summary>Hint 3</summary>

Shrink from the left until maximum−minimum ≤ limit.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Walkthrough](Explanation.md) · [Edge cases](TestCases.md)
