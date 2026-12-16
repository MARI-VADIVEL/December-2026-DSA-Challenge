# Daily overview

Daily target: five new exercises.

Start with inclusive range pruning. Use #701 as the 30-minute mock: name the discarded subtree before coding, trace insertion on both a balanced tree and a chain, and explain the height bound. Record actual minutes and hints privately. Finish with ancestor bounds, inorder rank and bottom-up subtree summaries.

[Week 2 assessment](../Weekly-Reviews/Week-02.md)

## Interview revision for December 16

Trace insertion of 5 into a BST with root 8, left child 3 and right child of 3 equal to 6. The search interval narrows from values below 8 to values between 3 and 8, then between 3 and 6. The new leaf fits there. Insertion visits one path of height h and uses constant extra space in the iterative version.

For the December 17 heap session, trace a size-two min-heap on [4, 1, 7, 3]. Explain what its root means after every insertion. After trimming to two elements, the final root is 4, the second largest value.
