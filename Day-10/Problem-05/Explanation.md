# Number of Visible People in a Queue

## Direct solution

For each observer scan right, counting successive record heights through the first taller person. O(n²) time and O(1) working space besides the result.

## Optimal algorithm and interview explanation

From the stack top outward, skyline heights increase. Each shorter skyline entry is visible now, then hidden by the current observer for anyone farther left. The nearest taller survivor is visible but blocks the rest. Replacing the popped prefix by the observer restores the skyline.

## Dry run

Start with 9. Height 2 sees 9. Height 6 pops 2 and sees 9. Height 3 sees 6. Height 8 pops 3 and 6, then sees the blocking 9, for a count of 3.

## Complexity

O(n) time and O(n) auxiliary space, plus the output.

## Common mistake

Counting only popped heights misses the taller blocker. Counting past the blocker adds hidden people.

## Append the tallest observer

For `[4,1,3]`, appending 5 adds one visible person for 4 and 3. The intervening 3 blocks 1 from seeing 5.

The appended person is visible exactly to strict suffix maxima. Existing pairs keep the same intervening heights. Scanning backwards with one maximum predicts every changed count.

See [PropertyTest.java](PropertyTest.java) for the executable check.
