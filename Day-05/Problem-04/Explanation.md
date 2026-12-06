# Number of Ways to Split Array

## Starting approach

Sum both sides for every cut: O(n²) time and O(1) space.

## Algorithm and interview explanation

Enumerate cuts after positions 0 through n−2. The running left sum gives the right sum by subtraction, even for negative numbers.

## Dry run

Total 4. Cut after 4: left 4 and right 0 qualifies. Cut after −2: both sums are 2, so equality qualifies too.

## Time and space

O(n) time and O(1) extra space.

## Common mistake

An int total can overflow. Counting the cut after the last value creates an empty right part.
