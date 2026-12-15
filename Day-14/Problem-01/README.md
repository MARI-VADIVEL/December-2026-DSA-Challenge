# #543 Diameter of Binary Tree

[Easy · LeetCode](https://leetcode.com/problems/diameter-of-binary-tree/) · Postorder heights · 15 minutes

Find the largest number of edges on any simple path in a binary tree. The endpoints may lie below the root.

**Example (level-order input)**　[8,4,9,2,6] → 3, for example 2 → 4 → 8 → 9.

**Constraints**　1–10,000 nodes, each value from −100 to 100.

## Progressive hints

<details><summary>Hint 1</summary>

Start with the height of a leaf.

</details>

<details><summary>Hint 2</summary>

Which two branches meet at the highest node of a path?

</details>

<details><summary>Hint 3</summary>

Compare their combined length with the best seen so far. Return just one height to the parent.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Edge cases](TestCases.md)
