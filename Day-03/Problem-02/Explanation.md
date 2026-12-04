# Sort Array By Parity

## Starting approach

Collect the evens and odds in two passes into an extra array, taking O(n) time and space.

## Algorithm and interview explanation

Scan with a read index. Swap each even value into the first free even position. Values between the write and read positions are odd, so the displaced value stays in the processed odd group.

## Dry run

Start with write=0. Skip 3. Swap 2 with 3 and advance write to 1. Swap 0 with 3 to finish at [2,0,3].

## Complexity

O(n) time and O(1) auxiliary space.

## Common mistake

Advancing the write index on an odd value leaves gaps in the even prefix.
