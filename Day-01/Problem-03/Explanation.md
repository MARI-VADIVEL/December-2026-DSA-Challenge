# Find All Lonely Numbers in the Array

## Starting approach

For each index scan all other indices for duplicates or neighbors in O(n²).

## Optimized approach

Count all values first. Scan the input again and emit each singleton whose neighboring values are absent. Completing the count pass ensures later neighbors are visible.

## Dry run

[4,7,7,9,10,0]: counts are 4→1, 7→2, 9→1, 10→1, 0→1. Keep 4, skip both 7s, discard 9 and 10 as neighbors, keep 0.

## Complexity

O(n) expected time, O(u) auxiliary space plus output.

## Interview explanation

Three membership tests capture all reasons a candidate can fail. A singleton can be emitted only once.

## Common mistake

A set alone loses duplicate counts.

## Trace exercise

For [1,2,5,5,8], compute all counts before checking the rows.

| value | frequency | neighbors present | emit |
|---|---|---|---|
| 1 | 1 | 2 | no |
| 2 | 1 | 1 | no |
| 5 | 2 | none | no |
| 8 | 1 | none | yes |
