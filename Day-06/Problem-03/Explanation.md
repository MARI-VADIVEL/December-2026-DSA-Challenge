# Search a 2D Matrix

## Starting approach

Scan every cell in O(rc) time and O(1) extra space.

## Algorithm and interview explanation

The row ordering makes row-major positions globally sorted. Binary search those positions. Position p lies at row p / cols and column p % cols, so no flattened copy is needed.

## Dry run

Flat positions 0–5 give midpoint 2, value 8. Search 3–5: midpoint 4 gives 16. Position 3 remains and gives 12.

## Complexity

O(log(rc)) time and O(1) extra space.

## Common mistake

Using the row count as the divisor can pass square-matrix tests but fail rectangular ones.
