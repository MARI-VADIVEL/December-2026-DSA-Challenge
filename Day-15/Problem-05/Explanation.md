# Maximum Sum BST in Binary Tree

## Baseline

Validate and sum each candidate subtree separately. A chain costs O(n²) time and O(h) stack space.

## Interview explanation

Process children first. Their extrema certify the cross-root inequalities, and their validity flags certify internal ordering. The parent then has an exact sum and new extrema. An invalid parent still has its valid descendants counted in the running best. Explicit frames keep a deep chain off the Java call stack.

## Dry run

Leaves 1 and 3 certify node 2, giving sum 6 and range [1,3]. The right leaf 4 gives sum 4. The root 5 fails because 4 is smaller than 5 on the right. Best stays 6.

## Complexity

O(n) time and O(h) auxiliary space. Every node produces one constant-size summary.

## Common mistake

A negative key can be part of a valid winning subtree. Include its actual sum. Only the global best starts at zero.

## Interview check — maximum BST subtree selection

Root 4 with children 2 and 6 forms a BST worth 12. Swapping the children makes the root invalid and leaves 6 as the best leaf.

A failed parent comparison must preserve both child results. A separate negative singleton checks that the empty choice remains available and a previous maximum is cleared.

[Executable checks](PropertyTest.java) are included in the daily test runner.
