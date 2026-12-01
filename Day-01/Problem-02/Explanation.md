# Largest Positive Integer That Exists With Its Negative

## Starting approach

Compare every pair for opposite signs and equal magnitude in O(n²).

## Optimized approach

Store seen numbers. When the opposite has already appeared, update the best magnitude. The later member of every valid pair triggers a check.

## Dry run

[-8,3,8,-3]: store -8 and 3. At 8 the best becomes 8. At -3 the pair qualifies but the best stays 8.

## Complexity

O(n) expected time, O(u) auxiliary space for u distinct values.

## Interview explanation

The second arrival detects the pair in either order; the running maximum handles multiple matches.

## Common mistake

Use the absolute value when updating the maximum.

## Trace exercise

The larger match arrives with a negative sign.

| value | opposite seen earlier | best |
|---|---|---|
| 6 | no | -1 |
| -2 | no | -1 |
| 2 | yes | 2 |
| -6 | yes | 6 |
