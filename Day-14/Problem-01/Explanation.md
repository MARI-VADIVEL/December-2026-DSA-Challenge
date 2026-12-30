# Diameter of Binary Tree

## Baseline

Recomputing both child heights at every node takes O(n²) time on a chain and O(h) space.

## Interview explanation and correctness

Use postorder. Treat an absent child as height zero and measure each child height in nodes. Their sum is exactly the number of edges in the longest path through this node. Return one plus the larger height. Every path has one highest node, so the largest candidate is the diameter. The reference stores postorder calls explicitly to handle deep trees.

## Dry run

Leaves 2 and 6 return height 1. At 4 the candidate is 2 and height is 2. Leaf 9 returns 1. At 8 the candidate becomes 2+1=3.

## Complexity

O(n) time and O(h) auxiliary space, where h is tree height.

## Common mistake

A single node has diameter zero. Returning the two-branch candidate to the parent would create a fork.

## Interview check — diameter across unequal branches

A root with a left chain of three edges and a right chain of two has diameter five. Changing every label leaves it unchanged.

The unique path between the tips uses both chains. No other pair is farther apart. Counting nodes instead of edges introduces an extra one, especially visible on a singleton.

[Run the example family](PropertyTest.java) with the daily test runner.
