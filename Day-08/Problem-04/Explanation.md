# Partition List

## Baseline

Collect references in two arrays and relink them. O(n) time and O(n) extra space.

## Optimal approach and interview explanation

After each visit the two chains hold the corresponding nodes of the processed prefix in encounter order. Appending at the tail preserves stability. Joining once yields the required partition.

## Dry run

Read 3 into high. Append 1 and 2 to low. Append 4 to high and the last 1 to low. Join [1,2,1] to [3,4].

## Complexity

O(n) time and O(1) auxiliary space.

## Common mistake

A stale next link at the high tail can create a cycle after joining.
