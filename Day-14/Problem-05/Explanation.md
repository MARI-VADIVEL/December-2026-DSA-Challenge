# Binary Tree Maximum Path Sum

## Baseline

Enumerate every starting node and walk all paths from it using parent links. O(n²) time and O(n) extra space.

## Interview explanation and correctness

Child results are the best downward gains, clamped at zero so an arm can be omitted. A path through the current highest node may take both gains. Updating the global best before clamping keeps the path nonempty even on all-negative input. Only one arm may continue upward. An explicit postorder stack handles long chains.

## Dry run

Leaves 15 and 7 offer positive gains. At 20 the complete candidate is 42, while the upward gain is 35. At −10 the candidate is −10+9+35=34, so 42 survives.

## Complexity

O(n) time and O(h) auxiliary space. Each node is pushed and popped once.

## Common mistake

Initializing the best to zero allows an empty path. Passing both arms upward would reuse the branching node.

## Interview check — maximum path through a fork

For a root 5 above a child 4 with children 6 and 7, the best path is 6→4→7, worth 17. Counting all four nodes would create a fork.

A path through the parent can use only one arm of the child. Vary the parent weight p and the answer becomes max(17,p+11). A second all-negative tree checks that state resets between calls.

[Run the example family](PropertyTest.java) with the daily test runner.
