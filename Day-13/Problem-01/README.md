# #589 N-ary Tree Preorder Traversal

[Easy · LeetCode](https://leetcode.com/problems/n-ary-tree-preorder-traversal/) · Ordered DFS · 15 minutes

Return the node values of an N-ary tree in preorder. Visit a parent first, then each child subtree from left to right. LeetCode supplies Node with val and children.

**Example**　Root 7 has children 2 and 5. Node 2 has child 9. Output [7,2,9,5].

**Constraints**　0–10,000 nodes, values 0–10,000, height at most 1,000. An empty tree has a null root.

## Hints

<details><summary>Hint 1</summary>

Write down when to record the parent value.

</details>

<details><summary>Hint 2</summary>

An explicit stack can store the roots of subtrees still to visit.

</details>

<details><summary>Hint 3</summary>

Which child should you push last so that the leftmost child is popped first?

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
