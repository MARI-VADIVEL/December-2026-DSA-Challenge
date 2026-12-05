# Grumpy Bookstore Owner

## Starting approach

Recompute rescued customers for every interval in O(n × minutes) time and O(1) extra space.

## Optimal approach and interview explanation

Sum the calm-minute customers once. Slide a window over the grumpy-minute counts and maximize that extra gain. The baseline is constant for every choice.

## Dry run

Baseline is 2. Gains over the three windows are 4, 5 and 6. Pick the last window and return 2 + 6.

## Complexity

O(n) time and O(1) extra space.

## Common mistake

Adding calm customers to the gain counts them twice.
