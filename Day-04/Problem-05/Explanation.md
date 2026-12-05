# Length of Longest Subarray With at Most K Frequency

## Starting approach

Extend every start with a fresh frequency map in expected O(n²) time and O(n) space.

## Optimal approach and interview explanation

Only the incoming value can violate the cap. Drop elements until it fits. Earlier starts would still violate the cap, so the retained interval is the longest legal one ending here.

## Dry run

The prefix [1,2,1] is valid. The next 1 creates a third copy. Drop the first 1, yielding [2,1,1]. Append 3 to reach length 4.

## Complexity

Expected O(n) time because each pointer advances at most n times. O(u) space for u distinct input values.

## Common mistake

Shrinking once can leave the offending count unchanged if a different value leaves.
