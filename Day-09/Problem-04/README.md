# 1209. Remove All Adjacent Duplicates in String II

Medium · Stack of run lengths · 30 minutes · [LeetCode](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string-ii/)

Remove k equal adjacent letters at a time. Continue after gaps close and return the final string.

**Constraints** — 1–100,000 lowercase English letters and 2 ≤ k ≤ 10,000.

**Example** — "abbbaac", k=3 → "c"

## Progressive hints

<details><summary>Hint 1</summary>

When do two old runs become neighbors?

</details>

<details><summary>Hint 2</summary>

Remember the length of the run ending at each stack position.

</details>

<details><summary>Hint 3</summary>

After appending the kth equal letter, shrink the stack by k.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Explanation](Explanation.md) · [Edge cases](TestCases.md)
