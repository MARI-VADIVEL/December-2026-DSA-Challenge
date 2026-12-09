# 1721. Swapping Nodes in a Linked List

Medium · Fixed pointer gap · 30 minutes · [LeetCode](https://leetcode.com/problems/swapping-nodes-in-a-linked-list/)

Swap the values of the kth node from the front and kth node from the back, counting from one. Return the head.

**Constraints** — 1–100,000 nodes, 1 ≤ k ≤ n, values 0–100.

**Example** — [1,3,5,7,9], k=2 → [1,7,5,3,9]

## Progressive hints

<details><summary>Hint 1</summary>

Locate the kth node from the front.

</details>

<details><summary>Hint 2</summary>

Keep that reference and start a second pointer at the head.

</details>

<details><summary>Hint 3</summary>

Advance the two pointers together until the leading one reaches the tail.

</details>

## After your attempt

[Walkthrough](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
