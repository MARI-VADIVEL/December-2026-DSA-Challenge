# 1673. Find the Most Competitive Subsequence

Medium · Greedy stack with a length budget · 30 minutes · [LeetCode](https://leetcode.com/problems/find-the-most-competitive-subsequence/)

Choose k entries in their original order. Return the lexicographically smallest possible sequence: at the first differing position the smaller value wins.

**Constraints** — 1–100,000 elements, values 0–1,000,000,000 and 1 ≤ k ≤ n.

**Example** — [5,2,4,1,3], k=3 → [2,1,3]

## Progressive hints

<details><summary>Hint 1</summary>

Which earlier choice can a smaller new value improve?

</details>

<details><summary>Hint 2</summary>

An earlier choice can be dropped only if enough positions remain.

</details>

<details><summary>Hint 3</summary>

After a pop, count the saved prefix plus every remaining input including the current element.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Walkthrough](Explanation.md) · [Test cases](TestCases.md)
