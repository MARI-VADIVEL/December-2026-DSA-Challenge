# Number of Submatrices That Sum to Target

## Starting approach

Build a 2D prefix table and test every rectangle in O(r²c²) time and O(rc) space.

## Algorithm and interview explanation

Fix both boundaries on the shorter dimension and extend the second boundary one step at a time. Add its cells into a line of totals. Each rectangle within this band corresponds to exactly one interval of the line. A prefix of sum p ends a target interval for every earlier prefix of sum p−target.

## Dry run

Top row alone compresses to [1,−1], giving one zero-sum range. Both rows give [1,0], contributing the right column. Bottom row alone gives [0,1], contributing its first cell. Total 3.

## Time and space

With a=min(rows,cols) and b=max(rows,cols), expected O(a²b) time and O(b) auxiliary space.

## Common mistake

Reset prefix counts for each band. Carrying them between bands counts rectangles with incompatible boundaries.
