# Group the People Given the Group Size They Belong To

## Starting approach

Sort IDs by requested size and partition each sorted run in O(n log n).

## Optimized approach

Append each ID to its size bucket. Move a full bucket to the output and remove its map entry so the next group of the same size gets a new list.

## Dry run

[2,1,2,2,2]: ID 0 waits for another 2. ID 1 forms [1]. ID 2 completes [0,2]. IDs 3 and 4 form [3,4].

## Complexity

O(n) expected time, O(n) auxiliary space in the worst case and O(n) output.

## Interview explanation

Each ID enters exactly one size-compatible bucket; the validity guarantee ensures no partial bucket remains.

## Common mistake

Clearing a list after adding it to the result also clears the stored group.

## Trace exercise

The second size-2 group must own a different list.

| ID | requested size | group emitted |
|---|---|---|
| 0 | 2 | none |
| 1 | 2 | [0,1] |
| 2 | 1 | [2] |
| 3 | 2 | none |
| 4 | 2 | [3,4] |
