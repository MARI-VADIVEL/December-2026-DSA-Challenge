# 23. Merge k Sorted Lists

Hard · K-way merge with a min-heap · 45 minutes · [LeetCode](https://leetcode.com/problems/merge-k-sorted-lists/)

Merge all sorted input chains into one nondecreasing list and return its head.

**Constraints** — 0–10,000 lists, at most 500 nodes per list and 10,000 nodes overall. Values range from −10,000 to 10,000.

**Example** — [[1,5],[2,3],[],[2,8]] → [1,2,2,3,5,8]

## Progressive hints

<details><summary>Hint 1</summary>

Where could the smallest remaining value be?

</details>

<details><summary>Hint 2</summary>

Keep only the first unused node of each nonempty chain.

</details>

<details><summary>Hint 3</summary>

When its head is removed from the heap, add that node’s successor.

</details>

## After your attempt

[Walkthrough](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
