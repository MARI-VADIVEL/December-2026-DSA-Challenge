# Backtracking practice

Budget 150 minutes. First trace the order of an ordinary DFS. For each later exercise, name the choice, what changes, and what a sibling must see after return. Compare the mutable subset path, tile inventory and grid with the queen masks passed by value.

## December 14 review

- [#589 N-ary Tree Preorder Traversal](https://leetcode.com/submissions/detail/2216519711/)
- [#90 Subsets II](https://leetcode.com/submissions/detail/2216524125/)
- [#1079 Letter Tile Possibilities](https://leetcode.com/submissions/detail/2216562865/) · [second accepted submission](https://leetcode.com/submissions/detail/2216567901/)
- [#1219 Path with Maximum Gold](https://leetcode.com/submissions/detail/2216563631/)

## Interview revision

In Subsets II, equal values may appear together along one path. Skip equal candidates only when they compete for the same choice. In Path with Maximum Gold, restore a visited cell before a sibling branch runs so that each path can explore it independently.

For December 15, trace the same binary tree using preorder DFS and level-order BFS. Predict the output before coding and record the time for each traversal separately.

## December 15 follow-up

[#52 N-Queens II](https://leetcode.com/submissions/detail/2217284891/) earned an accepted verdict on December 15 and counts toward its December 14 assignment set.
