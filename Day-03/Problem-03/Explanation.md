# Maximum Distance Between a Pair of Values

## Starting approach

Enumerate all valid index combinations in O(mn) time.

## Algorithm and interview explanation

For each j, discard left indices whose values exceed b[j]. Since b never increases those indices can never help again. The first surviving i maximizes distance whenever i≤j.

## Dry run

At j=0 use i=0, distance 0. At j=1 discard 8 and use 4. At j=2 keep i=1 for distance 1. At j=3 discard 4 and use 2, again distance 1.

## Complexity

O(m+n) time and O(1) extra space.

## Common mistake

Reversing the inequality rejects equal values, which can form the best pair.
