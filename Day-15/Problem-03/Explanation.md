# Validate Binary Search Tree

## Baseline

For each root, rescan its descendants for violations. This takes O(n²) time on a chain and O(h) traversal space.

## Interview explanation

The open interval carries all comparisons made above this node. A left child inherits the old lower bound and gains the parent as its upper bound. A right child inherits the upper bound and gains a new lower bound. Passing every interval test establishes the BST definition recursively.

## Dry run

5 fits the full interval. Node 8 must exceed 5. Its left child 4 must be strictly between 5 and 8, so the check fails.

## Complexity

O(n) time, O(h) auxiliary stack. A valid tree requires checking every key.

## Common mistake

Parent-only comparisons miss violations across levels. An int sentinel rejects a legal minimum or maximum int key.

## Interview check — ancestor bounds

Root 8 has left child 3. A right child 9 under 3 satisfies its parent but exceeds the root bound.

The left subtree inherits a strict upper bound of 8. Moving that grandchild from 7 to 8 tests equality, and moving it to 9 tests a clear violation.

[Executable checks](PropertyTest.java) are included in the daily test runner.
