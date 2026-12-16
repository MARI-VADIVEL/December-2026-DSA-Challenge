# #1373 Maximum Sum BST in Binary Tree

[Hard · LeetCode](https://leetcode.com/problems/maximum-sum-bst-in-binary-tree/) · Summarize each subtree in postorder · 45 minutes

Find the largest key sum of a rooted subtree that is a strict BST. Return zero when the empty BST is the best choice. A subtree includes all descendants of its root.

**Example (level-order trees)**　[5,2,4,1,3] → 6 from the subtree [2,1,3].

**Constraints**　1–40,000 nodes, each key within ±40,000.

## Progressive hints

<details><summary>Hint 1</summary>

A valid child alone cannot certify its parent.

</details>

<details><summary>Hint 2</summary>

Which extremes must each child report?

</details>

<details><summary>Hint 3</summary>

Combine validity, minimum, maximum and sum. Keep the best valid sum across all roots.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
