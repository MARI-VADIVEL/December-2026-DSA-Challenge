# 86. Partition List

Medium · Stable partition with dummy heads · 30 minutes · [LeetCode](https://leetcode.com/problems/partition-list/)

Place nodes smaller than x first and the remaining nodes second. Keep the original order within each group.

**Constraints** — 0–200 nodes, values from −100 to 100 and x from −200 to 200.

**Example** — [3,1,2,4,1], x=3 → [1,2,1,3,4]

## Progressive hints

<details><summary>Hint 1</summary>

Which group receives a value equal to x?

</details>

<details><summary>Hint 2</summary>

Maintain a tail for each group.

</details>

<details><summary>Hint 3</summary>

Detach each node before appending, then join the chains.

</details>

## After your attempt

[Walkthrough](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
