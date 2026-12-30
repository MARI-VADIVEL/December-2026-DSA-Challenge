# Sum Root to Leaf Numbers

## Baseline

Build and parse a separate digit string for each path. With immutable prefix copies this can take O(nh) time and O(h²) live prefix storage.

## Interview explanation and correctness

At entry the prefix encodes the digits above this node. Multiplying by ten and adding the node digit extends that path once. A leaf contributes the full number, and disjoint child subtrees contribute sums that can be added.

## Dry run

Start with 4, then carry 49 to its children to produce 495 and 491. The right child of 4 receives prefix 4 and produces 40. Sum 1026.

## Complexity

O(n) time and O(h) call stack.

## Common mistake

A node with only one child is internal. Returning its prefix early drops the last digits.

## Interview check — decimal path extension

Paths 12 and 13 sum to 25. Adding a final digit 4 to each yields 124 and 134, summing to 258.

Appending digit d to every leaf multiplies the previous sum by ten and adds d once per leaf. Include zero to distinguish a zero-valued child from a missing child.

[Run the example family](PropertyTest.java) with the daily test runner.
