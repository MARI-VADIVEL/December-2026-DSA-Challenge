# Find Largest Value in Each Tree Row

## Baseline

Scanning from the root separately for each target depth takes O(nh) time and O(h) stack space.

## Interview explanation and correctness

The queue initially contains exactly the current level. Freeze its size, inspect those nodes and append their children behind them. At the end of that many removals the next level is ready, and the accumulator covers exactly one level.

## Dry run

Start with [4] and record 4. Process [−2,7] and record 7. Process [8,3,−5] and record 8.

## Complexity

O(n) time and O(w) queue space for maximum width w, plus O(h) returned values.

## Common mistake

Starting the maximum at zero gives a wrong result for negative rows. A loop bound that reads the changing queue size can mix depths.

## Interview check — negative level maxima

Levels [−8], [−9,−4], [−7,−3] give maxima −8, −4, −3. A zero initial maximum fails on every level.

Swapping left and right children preserves the set of values at each depth. Adding a fixed amount to every value shifts each maximum by that amount.

[Run the example family](PropertyTest.java) with the daily test runner.
