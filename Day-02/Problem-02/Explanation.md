# Check if Number Has Equal Digit Count and Digit Value

## Starting approach

For every position, rescan the string and count that digit in O(n²) time.

## Optimal algorithm

Build ten frequency counters, then compare the digit at each index i with count[i].

## Dry run

1210 → counts of 0,1,2,3 are 1,2,1,0. Read positions left to right: each digit equals its corresponding count.

## Complexity

O(n) time and O(1) extra space.

## Interview explanation

The index identifies which digit we count. The character at that index states how many copies to expect.

## Common mistake

Allocate ten counters even for a one-character input like 9.
