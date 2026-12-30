# N-ary Tree Preorder Traversal

## Baseline

A recursive visit emits the node and calls visit on each child. It takes O(N) time and O(height) stack space. The explicit stack handles the iterative follow-up and avoids deep Java recursion.

## Algorithm and correctness

The next subtree to visit is always at the top of the stack. Emitting its root handles the parent. Pushing children in reverse puts the first child on top while preserving the order of all older subtrees.

## Dry run

Pop 7 and push 5, then 2. Pop 2 and push 9. Pop 9, then 5. The output is [7,2,9,5].

## Complexity

O(N) time for array-backed child lists. The stack uses O(N) space in a wide tree, in addition to O(N) output.

## Interview revision

Explain why a traversal can append permanently to its answer, while a candidate path for a subset must be restored.

**Common mistake**　Forward push order visits siblings backward. A leaf has an empty child list.

## Interview check — preorder subtree boundaries

A root 0 with children 1 and 2, where 1 has child 3, visits 0,1,3,2. Moving 2 first gives 0,2,1,3.

Each child contributes a contiguous traversal block. Reordering children moves whole blocks while preserving the order inside each block. A stack must account for its last-in-first-out order.

[Run the example family](PropertyTest.java) with the daily test runner.
