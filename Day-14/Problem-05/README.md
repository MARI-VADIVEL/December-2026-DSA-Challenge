# #124 Binary Tree Maximum Path Sum

[Hard · LeetCode](https://leetcode.com/problems/binary-tree-maximum-path-sum/) · Postorder path gains · 45 minutes

Find the maximum sum of a nonempty simple path. It can start and finish at any nodes.

**Example (level-order input)**　[−10,9,20,null,null,15,7] → 42 from 15 → 20 → 7.

**Constraints**　1–30,000 nodes, values −1,000 to 1,000.

## Progressive hints

<details><summary>Hint 1</summary>

A negative child contribution can be omitted.

</details>

<details><summary>Hint 2</summary>

Consider a complete path whose highest node is the current node.

</details>

<details><summary>Hint 3</summary>

What single branch could still connect to the parent?

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Edge cases](TestCases.md)
