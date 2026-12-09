# 160. Intersection of Two Linked Lists

Easy · Pointer switching · 15 minutes · [LeetCode](https://leetcode.com/problems/intersection-of-two-linked-lists/)

Return the first physical node shared by two acyclic lists, or null when they are disjoint. Preserve both lists.

**Constraints** — Each list has 1–30,000 nodes. Values are 1–100,000. Sharing is defined by node identity.

**Example** — A = 4 → shared(7 → 9), B = 2 → 3 → shared(7 → 9). Return the shared node holding 7.

## Progressive hints

<details><summary>Hint 1</summary>

Could two different nodes store 7?

</details>

<details><summary>Hint 2</summary>

Let each pointer visit both lists.

</details>

<details><summary>Hint 3</summary>

At null, continue at the other head. Stop on reference equality.

</details>

## After your attempt

[Walkthrough](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
