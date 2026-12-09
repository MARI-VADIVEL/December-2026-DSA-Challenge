# Merge k Sorted Lists

## Baseline

Scan all k heads to select each next node, taking O(k + Nk) time for N nodes and O(1) auxiliary space if you update the input array.

## Optimal approach and interview explanation

Each active list contributes its smallest remaining node. The heap minimum is therefore globally smallest. Replacing it with its successor restores the invariant. Equal values may come from either chain.

## Dry run

Start with heads 1,2,2. Emit 1 and offer 5. Emit the two 2s and offer their successors 3 and 8. The remaining heads leave in order 3,5,8.

## Complexity

O(k + N log(h+1)) time and O(h+1) auxiliary space, where h is the number of nonempty chains.

## Common mistake

Inserting null into PriorityQueue throws an exception. Skip empty lists.
