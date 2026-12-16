# #230 Kth Smallest Element in a BST

[Medium · LeetCode](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) · Stop inorder traversal at rank k · 30 minutes

Return the kth smallest key of a BST, counting from one.

**Example (level-order trees)**　[5,3,7,2,4], k = 3 → 4.

**Constraints**　1 ≤ k ≤ n ≤ 10,000. Keys are in [0,10,000].

## Progressive hints

<details><summary>Hint 1</summary>

Which traversal yields sorted keys?

</details>

<details><summary>Hint 2</summary>

A stack can defer ancestors while you walk left.

</details>

<details><summary>Hint 3</summary>

Count a node when you pop it. Stop as soon as its rank is k.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
