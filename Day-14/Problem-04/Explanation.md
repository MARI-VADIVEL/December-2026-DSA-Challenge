# Binary Tree Right Side View

## Baseline

A left-to-right level-order traversal can record the final node in each layer in O(n) time and O(w) queue space.

## Interview explanation and correctness

Right-first preorder visits nodes at any given depth from right to left. The first visit at that depth fixes its visible value. Continue into both subtrees because the left subtree can extend below the right.

## Dry run

Visit 1 and record it at depth 0. Visit 3 first at depth 1. Later visit 2 at depth 1 and leave the answer alone. Node 5 opens depth 2, giving [1,3,5].

## Complexity

O(n) time, O(h) auxiliary stack and O(h) output.

## Common mistake

Following only right children misses visible nodes in a deeper left subtree.

## Interview check — right view after branch exhaustion

A root 1 has children 2 and 3. If only 2 has a child 4, the right view is [1,3,4].

The rightmost node can belong to the left subtree once the right subtree ends. Extending the right branch by one level hides exactly the left node at that depth. Deeper left nodes remain visible.

[Run the example family](PropertyTest.java) with the daily test runner.
