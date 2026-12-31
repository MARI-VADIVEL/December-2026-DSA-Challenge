# Insert into a Binary Search Tree

## Baseline

Collect keys in sorted order, insert the new key into that list, and rebuild a BST. This costs O(n) time and space.

## Interview explanation

Each comparison preserves the allowable interval inherited from all ancestors. At an empty child, the key satisfies every ancestor bound, so attaching a leaf preserves the BST property. Return the original root for a nonempty tree.

## Dry run

5 < 8 so go left. 5 > 3 so go right. 5 < 6 and its left child is empty. Attach 5 there.

## Complexity

O(h) time and O(1) auxiliary space. A balanced tree gives logarithmic height and a chain gives linear height.

## Common mistake

Returning the inserted leaf loses the caller’s handle to the root.

## Interview check — insertion order and key preservation

Inserting 3,1,2 creates a different shape from inserting 1,2,3. Both must read 1,2,3 in order.

Each insertion fills a missing link while preserving earlier keys. A sorted set after each operation provides the expected inorder sequence independently of tree shape.

[Executable checks](PropertyTest.java) are included in the daily test runner.
