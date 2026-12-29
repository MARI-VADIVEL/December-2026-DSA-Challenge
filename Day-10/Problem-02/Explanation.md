# Maximum Width Ramp

## Direct solution

Try all ordered pairs and keep the longest qualifying width. O(n²) time and O(1) extra space.

## Optimal algorithm and interview explanation

A previous equal or smaller value dominates a later left endpoint. The stack therefore needs only strict prefix minima. Scanning right to left finds the farthest compatible endpoint first for every popped index. Width zero also safely discards an index that cannot form a positive-width ramp.

## Dry run

Candidate left indices are [0,1,3] with values [8,3,2]. At j=4 the value 4 matches indices 3 and 1, giving widths 1 and 3. The remaining value 8 gets no positive width.

## Complexity

O(n) time and O(n) auxiliary space across the two scans.

## Common mistake

Equality is allowed for a ramp. Keep the earliest copy of an equal left value.

## Reverse and complement

For `[6,0,8,2]`, indices 1 and 3 give width 2. Reverse and subtract each value from 10 to obtain `[8,2,10,4]`. Indices 0 and 2 retain width 2.

A pair (i,j) maps to (n−1−j,n−1−i). Complementing flips the comparison back and the difference of indices stays j−i. The mapping is reversible, including for ties.

See [PropertyTest.java](PropertyTest.java) for the executable check.
