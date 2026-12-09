# Swapping Nodes in a Linked List

## Baseline

Copy node references into an array, then swap values at k−1 and n−k. O(n) time and O(n) space.

## Optimal approach and interview explanation

A runner starting at the kth node has n−k steps to the tail. Moving another pointer those same steps from the head lands at position n−k+1, exactly kth from the end.

## Dry run

Front=3. Runner visits 5,7,9 while back visits 3,5,7. Swap 3 and 7.

## Complexity

O(n) time and O(1) auxiliary space.

## Common mistake

Stopping at null instead of the tail advances the back pointer one extra step.
