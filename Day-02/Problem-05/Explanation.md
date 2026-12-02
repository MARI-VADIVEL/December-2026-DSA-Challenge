# Minimum Length of String After Deleting Similar Ends

## Starting approach

Repeatedly copying the middle substring after trimming may cost O(n²) time.

## Optimal algorithm

Keep left and right indices. When both ends match and are different positions, consume the entire run of that letter from each end. A partial trim that leaves the letter on one side alone gets stuck; if it leaves both ends matching, the remaining copies can still be removed.

## Dry run

aabcca: remove aa and a → bcc. The ends b and c differ; stop with length 3.

## Complexity

O(n) time and O(1) extra space.

## Interview explanation

Each pointer passes each removed position at most once. Crossing pointers means the whole string can be removed.

## Common mistake

A single remaining character cannot act as both prefix and suffix. All-equal strings of length ≥2 can disappear.
