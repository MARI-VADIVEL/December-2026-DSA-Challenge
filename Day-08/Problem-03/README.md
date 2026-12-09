# 2095. Delete the Middle Node of a Linked List

Medium · Fast and slow pointers · 30 minutes · [LeetCode](https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/)

Delete the node at zero-based position floor(n/2) and return the resulting head.

**Constraints** — 1–100,000 nodes, values 1–100,000.

**Example** — [4,7,8,9] → [4,7,9]

## Progressive hints

<details><summary>Hint 1</summary>

Which middle index does an even length require?

</details>

<details><summary>Hint 2</summary>

Move fast two steps per slow step.

</details>

<details><summary>Hint 3</summary>

Track the predecessor of slow so you can bypass it.

</details>

## After your attempt

[Walkthrough](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
