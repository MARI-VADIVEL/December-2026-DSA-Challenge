# Remove All Adjacent Duplicates in String II

## Direct approach

Search for one removable block, erase it and restart. Repeated copying can take O(n²) time and O(n) temporary space.

## Stack algorithm and interview explanation

The active prefix contains all survivors. Each position remembers the length of the equal-letter run ending there. Removing k letters exposes an earlier stack position whose stored run length is still valid.

## Dry run

a → ab → abb → a after the third b. The next two a letters complete aaa and erase it. The final c survives.

## Complexity

O(n) time and O(n) auxiliary space. Each input character is appended once.

## Common mistake

Resetting the exposed run to zero misses cascades across deleted blocks.

## Restore the earlier run

For `aabbba` with k=3, deleting `bbb` restores a run of two a characters. The last a then clears the entire string.

A run of k copies contributes zero after reduction. Inserting one between two fragments of the same letter leaves their combined count unchanged modulo k. A counter reset to zero would lose the left fragment.

See [PropertyTest.java](PropertyTest.java) for the executable check.
