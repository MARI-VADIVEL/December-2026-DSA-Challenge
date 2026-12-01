# Count Number of Bad Pairs

## Starting approach

Check every pair in O(n²).

## Optimized approach

A good pair satisfies nums[i] - i = nums[j] - j. At j there are j earlier indices. Subtract the prior frequency of the matching key to count only bad pairs ending here.

## Dry run

[2,3,2,5]: keys are 2,2,0,2. New bad counts are 0,0,2,1. Total = 3.

## Complexity

O(n) expected time, O(u) auxiliary space for u distinct keys.

## Interview explanation

Each pair has a unique right endpoint, so summing new bad pairs counts each one exactly once.

## Common mistake

The answer can exceed int. Count earlier keys before inserting the current key.

## Trace exercise

For [4,5,6,4], only the last index creates bad pairs.

| index | value minus index | prior matches | new bad pairs |
|---|---|---|---|
| 0 | 4 | 0 | 0 |
| 1 | 4 | 1 | 0 |
| 2 | 4 | 2 | 0 |
| 3 | 1 | 0 | 3 |
