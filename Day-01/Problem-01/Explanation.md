# Maximum Number of Pairs in Array

## Starting approach

Try every unused pair; repeated scans take O(n²).

## Optimized approach

Toggle a boolean for each value. A true flag means one earlier copy awaits a partner. Every second copy completes a pair; other values cannot affect that match.

## Dry run

[4,4,4,2,2]: the first 4 waits; the second completes pair 1; the third waits. The first 2 waits; the second completes pair 2. One 4 remains.

## Complexity

O(n) time, O(1) auxiliary space for 101 flags.

## Interview explanation

Each pair consumes two equal values. Pairing immediately reaches floor(count/2) for each value.

## Common mistake

Subtract two elements per pair when computing leftovers.

## Trace exercise

[0,0,1,0] gives [1,2].

| value | unmatched after step | total pairs |
|---|---|---|
| 0 | {0} | 0 |
| 0 | {} | 1 |
| 1 | {1} | 1 |
| 0 | {0,1} | 1 |
