# #199 Binary Tree Right Side View

[Medium · LeetCode](https://leetcode.com/problems/binary-tree-right-side-view/) · Right-first depth-first search · 30 minutes

Return the values visible from the right side, one per level, top to bottom.

**Example (level-order input)**　[1,2,3,null,5] → [1,3,5].

**Constraints**　0–100 nodes, values −100 to 100.

## Progressive hints

<details><summary>Hint 1</summary>

A visible node can belong to the left subtree.

</details>

<details><summary>Hint 2</summary>

At one fixed depth, which subtree should you visit first?

</details>

<details><summary>Hint 3</summary>

Append only on the first visit to a depth.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Edge cases](TestCases.md)
