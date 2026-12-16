# #98 Validate Binary Search Tree

[Medium · LeetCode](https://leetcode.com/problems/validate-binary-search-tree/) · Propagate strict ancestor bounds · 30 minutes

Decide whether every node obeys the strict BST ordering imposed by all its ancestors.

**Example (level-order trees)**　[5,2,8,null,null,4,9] → false. The 4 is in the right subtree of 5.

**Constraints**　1–10,000 nodes with any signed 32-bit value.

## Progressive hints

<details><summary>Hint 1</summary>

Check a grandchild against the root.

</details>

<details><summary>Hint 2</summary>

Represent the interval each node is allowed to occupy.

</details>

<details><summary>Hint 3</summary>

Replace just one bound when you descend. Use endpoints wider than int.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
