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
