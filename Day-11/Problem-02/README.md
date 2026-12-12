# 622. Design Circular Queue

Medium · Fixed-capacity ring buffer · 30 minutes · [LeetCode](https://leetcode.com/problems/design-circular-queue/)

Implement MyCircularQueue(k) with enQueue, deQueue, Front, Rear, isEmpty and isFull. Insert and remove return success flags. Reading an empty end returns −1. Use your own storage.

**Constraints** — Capacity 1–1000. Values 0–1000. Up to 3000 operations.

**Example** — Capacity 2: insert 4, insert 9, remove, insert 7 → Front() = 9 and Rear() = 7.

## Progressive hints

<details><summary>Hint 1</summary>

What happens to a freed slot at the front?

</details>

<details><summary>Hint 2</summary>

Use a head index and a live element count.

</details>

<details><summary>Hint 3</summary>

The next insertion slot is (head + size) modulo capacity.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Walkthrough](Explanation.md) · [Edge cases](TestCases.md)
