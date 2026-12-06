# Find the Highest Altitude

## Starting approach

Recompute the sum from the start for each stop: O(n²) time and O(1) space.

## Algorithm and interview explanation

After each gain, current is the sum of all gains through that stop. Updating the maximum compares every reachable altitude exactly once.

## Dry run

Start at 0. After −4 the altitude is −4 and the best stays 0. After +6 it is 2, a new best. After −1 it is 1, so return 2.

## Time and space

O(n) time and O(1) auxiliary space.

## Common mistake

Initializing best to the first gain misses the starting altitude on a downhill trip.
