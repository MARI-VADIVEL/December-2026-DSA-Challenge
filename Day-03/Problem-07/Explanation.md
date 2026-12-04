# Get the Maximum Score

## Starting approach

Enumerating whether to switch at every intersection gives exponentially many choices.

## Algorithm and interview explanation

Merge the arrays in value order. Maintain the best total ending on each path. At equality synchronize both totals to the larger total plus the common value once. The future choices depend only on the current common value, so the smaller past total can be discarded.

## Dry run

Before 4 the totals are 2 and 1. At 4 both become 6. Next the totals are 14 and 13. At 10 both become 24.

## Complexity

O(m+n) time and O(1) auxiliary space.

## Common mistake

Use long totals. Applying the modulus before comparing can make the larger score appear smaller.
