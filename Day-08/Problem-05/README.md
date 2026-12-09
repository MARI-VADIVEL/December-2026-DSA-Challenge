# 92. Reverse Linked List II

Medium · In-place sublist reversal · 30 minutes · [LeetCode](https://leetcode.com/problems/reverse-linked-list-ii/)

Reverse nodes from positions left through right, inclusive, and reconnect the surrounding list. Positions start at one.

**Constraints** — 1–500 nodes, values from −500 to 500 and 1 ≤ left ≤ right ≤ n.

**Example** — [2,4,6,8,9], left=2, right=4 → [2,8,6,4,9]

## Progressive hints

<details><summary>Hint 1</summary>

Find the node just before left.

</details>

<details><summary>Hint 2</summary>

The original first node of the segment will become its tail.

</details>

<details><summary>Hint 3</summary>

Repeatedly move its successor to the front of the segment.

</details>

## After your attempt

[Walkthrough](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
