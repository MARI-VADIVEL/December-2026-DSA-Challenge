# 946. Validate Stack Sequences

Medium · Simulating push and pop · 30 minutes · [LeetCode](https://leetcode.com/problems/validate-stack-sequences/)

Given the input order and a proposed output order, decide whether one stack can produce that output.

**Constraints** — 1–1,000 distinct input values from 0–1,000. Output is a permutation of the input.

**Example** — [1,2,3] and [2,3,1] → true

## Progressive hints

<details><summary>Hint 1</summary>

What must happen before the next requested output can leave?

</details>

<details><summary>Hint 2</summary>

Push until the requested value appears at the top.

</details>

<details><summary>Hint 3</summary>

Pop consecutive matches before reading another input.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Explanation](Explanation.md) · [Edge cases](TestCases.md)
