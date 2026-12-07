# Capacity To Ship Packages Within D Days

## Starting approach

Test every capacity from the largest weight to total S in O(nS) time and O(1) space.

## Algorithm and interview explanation

Greedy loading reaches the furthest possible package on day one. Repeating from there reaches at least as far by each subsequent day as any other legal schedule. Its day count tests feasibility. A feasible capacity stays feasible when increased.

## Dry run

Search [4,11]. At 7, ship [3,2,2] then [4], so high=7. At 5, [3,2], [2], [4] take three days, so low=6. At 6, [3,2] and [2,4] fit. Return 6.

## Complexity

O(n log(S+1)) time and O(1) extra space.

## Common mistake

Keep the original package order. A package that overflows the day starts the next day.
