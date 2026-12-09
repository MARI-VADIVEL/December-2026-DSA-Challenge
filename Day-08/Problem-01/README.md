# 1290. Convert Binary Number in a Linked List to Integer

Easy · Binary accumulation · 15 minutes · [LeetCode](https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/)

Read the bits from head to tail and return the integer they represent, most significant bit first.

**Constraints** — 1–30 nodes, each containing 0 or 1.

**Example** — [1,1,0,1] → 13

## Progressive hints

<details><summary>Hint 1</summary>

What is the value of a one-bit prefix?

</details>

<details><summary>Hint 2</summary>

Appending a bit shifts all previous bits one place.

</details>

<details><summary>Hint 3</summary>

Double the prefix value, then add the current bit.

</details>

## After your attempt

[Walkthrough](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
