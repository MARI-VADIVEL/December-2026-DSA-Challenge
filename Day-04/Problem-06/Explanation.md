# Number of Substrings Containing All Three Characters

## Starting approach

Grow a frequency array from each start and check each end in O(n²) time and O(1) space.

## Optimal approach and interview explanation

After shrinking, left is the first start whose window misses a letter. Every earlier start works because extending to the left preserves coverage. Add left for this end.

## Dry run

At a and b, add zero. At c, drop the initial a and add 1 for abc. At the final a, drop b and add 2 for abca and bca.

## Complexity

O(n) time and O(1) extra space.

## Common mistake

Adding just one when coverage is reached misses overlapping qualifying substrings.
