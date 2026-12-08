# Non-overlapping Intervals

## Starting approach

Sort and compute the longest compatible chain ending at each interval by checking all predecessors. O(n²) time and O(n) extra space.

## Optimal approach and interview explanation

Sort by finish time and keep an interval when its start reaches the last kept end. Exchanging any optimal first choice for the earliest finish preserves every possible later choice. Apply the same argument after each choice.

## Dry run

Consider [1,2], [2,4], [1,5], [4,6]. Keep the first two, skip [1,5], then keep [4,6]. Three kept out of four means one removal.

## Time and space complexity

O(n log n) time and O(n) sorting workspace. The scan uses O(1) space.

## Common mistake

Initializing the last end to zero can reject valid negative-time intervals.
