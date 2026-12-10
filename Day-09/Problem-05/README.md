# 32. Longest Valid Parentheses

Hard · Unmatched-index boundaries · 45 minutes · [LeetCode](https://leetcode.com/problems/longest-valid-parentheses/)

Find the length of the longest contiguous substring of balanced parentheses. A balanced substring can be nested or contain adjacent balanced groups.

**Constraints** — 0–30,000 characters, each an opening or closing parenthesis.

**Example** — ")()())" → 4

## Progressive hints

<details><summary>Hint 1</summary>

Which index blocks a valid suffix?

</details>

<details><summary>Hint 2</summary>

Start with a boundary just before index zero.

</details>

<details><summary>Hint 3</summary>

After matching a close, subtract the new stack top from its index.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Explanation](Explanation.md) · [Edge cases](TestCases.md)
