# Interval List Intersections

## Starting approach

Test every pair in O(mn) time and O(1) extra space beyond output.

## Optimal approach and interview explanation

Emit [max(start),min(end)] when its endpoints are ordered. Advance the interval ending earlier because the next opposite interval starts after the current opposite end. If both end together, both can advance.

## Dry run

[1,4] against [4,8] yields [4,4]. Advance the first list. [7,9] against [4,8] yields [7,8]. The second list ends.

## Time and space complexity

O(m+n) time and O(k) storage for k returned intersections.

## Common mistake

Use ≤ when emitting a single-point intersection.
