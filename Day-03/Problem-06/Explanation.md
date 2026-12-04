# Shortest Subarray to be Removed to Make Array Sorted

## Starting approach

Enumerate all removed intervals and scan each remainder in O(n³) time.

## Algorithm and interview explanation

Find the longest sorted suffix. Removing everything before it gives an initial answer. Scan sorted prefix endpoints and advance the suffix pointer until the join is valid. Larger prefix values cannot use an earlier suffix start.

## Dry run

Suffix [2,4] starts at 3, so removing 3 works. Prefix ending at 1 can join at 2 for a gap of 2. Ending at 3 can join at 4 for a gap of 2. Ending at 5 leaves no suffix. Best is 2.

## Complexity

O(n) time and O(1) extra space.

## Common mistake

Count only positions strictly between the kept endpoints.
