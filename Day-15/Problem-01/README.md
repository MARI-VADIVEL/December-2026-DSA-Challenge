# #938 Range Sum of BST

[Easy · LeetCode](https://leetcode.com/problems/range-sum-of-bst/) · Prune by interval · 15 minutes

Sum the keys inside an inclusive interval in a BST.

**Example (level-order trees)**　Tree [8,3,12,1,6], interval [3,8] → 17.

**Constraints**　1–20,000 unique nodes. Keys and both inclusive bounds are in [1,100,000].

## Progressive hints

<details><summary>Hint 1</summary>

Can a left descendant exceed its parent?

</details>

<details><summary>Hint 2</summary>

At a key below low, which whole subtree can you discard?

</details>

<details><summary>Hint 3</summary>

Test inclusion separately from eligibility to explore each child.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
