# Distance Between Bus Stops

## First approach

Walk clockwise from each endpoint to the other and compare the totals. This also takes O(n) time and O(1) space.

## Algorithm and correctness

Sum all segments and also sum those between the lower and higher endpoint. The complementary arc costs total minus that subtotal. Nonnegative lengths ensure an extra lap never improves a route.

## Dry run

From stop 1 to 3 the segment sum is 1+6=7. The loop total is 13. The other arc costs 6, so return 6.

## Complexity

O(n) time and O(1) auxiliary space.

## Interview rehearsal

Explain why two arc lengths exhaust the possibilities even when one segment has zero length.

**Common mistake** · Including the segment at the higher endpoint overshoots the destination.
