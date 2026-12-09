# Reverse Linked List II

## Baseline

Store the segment nodes in an array and reconnect in reverse order. O(n) time and O(right−left+1) auxiliary space.

## Optimal approach and interview explanation

Keep the predecessor fixed. The processed segment is reversed and ends at the original left node. Moving its successor to the front grows the reversed segment by one while keeping the untouched suffix connected.

## Dry run

Predecessor=2 and segment tail=4. Move 6 ahead of 4 → [2,6,4,8,9]. Move 8 ahead of 6 → [2,8,6,4,9].

## Complexity

O(right) time, O(n) worst case, and O(1) auxiliary space.

## Common mistake

Returning head after reversing from position one loses the new front. Return dummy.next.
