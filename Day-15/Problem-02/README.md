# #701 Insert into a Binary Search Tree

[Medium · LeetCode](https://leetcode.com/problems/insert-into-a-binary-search-tree/) · Follow one search path · 30 minutes

Insert a new unique key into a BST and return the resulting root. Any valid insertion is allowed.

**Example (level-order trees)**　[8,3,12,1,6], insert 5 → [8,3,12,1,6,null,null,null,null,5].

**Constraints**　0–10,000 nodes. Existing keys and the new key lie within ±100,000,000. The new key is absent.

## Progressive hints

<details><summary>Hint 1</summary>

Handle an empty tree first.

</details>

<details><summary>Hint 2</summary>

Compare the new key with the current node.

</details>

<details><summary>Hint 3</summary>

Attach a new leaf at the first empty child on the chosen side.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
