# Binary-tree practice

Budget 150 minutes. Begin with a postorder trace for diameter. Carry a prefix down the next tree, then summarize levels with BFS and compare that to right-first DFS. Finish by adapting the diameter recurrence to weighted paths.

For timed review, predict preorder and level order on [4,2,7,1,3]. Record each implementation time separately in private practice notes, then explain which traversal uses height and which uses width.

## December 15 review

[#543 Diameter of Binary Tree](https://leetcode.com/submissions/detail/2217286656/) and [#129 Sum Root to Leaf Numbers](https://leetcode.com/submissions/detail/2217294188/) earned accepted verdicts. In diameter, a child returns one height while the parent can join two heights. In digit sums, a parent passes a decimal prefix down and each leaf contributes one complete number.

[Week 2 assessment](../Weekly-Reviews/Week-02.md)
