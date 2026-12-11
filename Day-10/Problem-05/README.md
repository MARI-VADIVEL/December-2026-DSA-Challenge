# 1944. Number of Visible People in a Queue

Hard · Visible skyline and the first blocker · 45 minutes · [LeetCode](https://leetcode.com/problems/number-of-visible-people-in-a-queue/)

For each person count people visible to their right. Two people can see each other when every intervening height is below both endpoint heights.

**Constraints** — 1–100,000 distinct heights, each 1–100,000.

**Example** — [8,3,6,2,9] → [3,1,2,1,0]

## Progressive hints

<details><summary>Hint 1</summary>

Looking right, which people have already been hidden by someone nearer?

</details>

<details><summary>Hint 2</summary>

Sweep from right to left, keeping the visible skyline.

</details>

<details><summary>Hint 3</summary>

Count each shorter person popped, then count the first taller survivor once.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Walkthrough](Explanation.md) · [Test cases](TestCases.md)
