# 907. Sum of Subarray Minimums

Medium · Minimum contribution by boundaries · 30 minutes · [LeetCode](https://leetcode.com/problems/sum-of-subarray-minimums/)

Add the minimum value of every nonempty contiguous subarray and return the sum modulo 1,000,000,007.

**Constraints** — 1–30,000 elements with values 1–30,000.

**Example** — [2,2,1] → 9

## Progressive hints

<details><summary>Hint 1</summary>

Count how many subarrays each occurrence represents.

</details>

<details><summary>Hint 2</summary>

Choose a consistent owner when the minimum occurs twice.

</details>

<details><summary>Hint 3</summary>

For a popped index, combine its possible starts and ends.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Walkthrough](Explanation.md) · [Test cases](TestCases.md)
