# Kth Smallest Element in a BST

## Baseline

Materialize the entire inorder sequence, then index element k−1. Time and space are O(n).

## Interview explanation

The left spine holds ancestors awaiting their turn. Each pop emits the smallest remaining key, then the right subtree supplies the next left spine. Stop on the kth pop. For repeated queries and updates, maintain subtree sizes so the left size directs each rank query in O(h). Update sizes along changed paths.

## Dry run

Push 5,3,2. Pop 2 at rank 1, then 3 at rank 2. Enter its right subtree and pop 4 at rank 3.

## Complexity

O(h+k) time and O(h) auxiliary space. Up to h pushed nodes can still be waiting when the kth pop occurs.

## Common mistake

Counting on push produces discovery order, which need not be sorted.

## Interview check — rank across tree shapes

The third key of [1,2,3,4,5] is 3 whether it lives at the root or at depth two.

An inorder walk enumerates the same ascending keys for every valid shape. Query all ranks in descending order to catch stale counters across calls.

[Executable checks](PropertyTest.java) are included in the daily test runner.
