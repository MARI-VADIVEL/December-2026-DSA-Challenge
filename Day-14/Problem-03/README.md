# #515 Find Largest Value in Each Tree Row

[Medium · LeetCode](https://leetcode.com/problems/find-largest-value-in-each-tree-row/) · Reduce one BFS level · 30 minutes

Return one maximum value per depth, starting with the root level.

**Example (level-order input)**　[4,-2,7,8,null,3,-5] → [4,7,8].

**Constraints**　0–10,000 nodes. Values span the full signed 32-bit range.

## Progressive hints

<details><summary>Hint 1</summary>

Place the root into a queue if it exists.

</details>

<details><summary>Hint 2</summary>

Record how many nodes belong to the current level before adding children.

</details>

<details><summary>Hint 3</summary>

Initialize each maximum so a negative-only level works.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Edge cases](TestCases.md)
