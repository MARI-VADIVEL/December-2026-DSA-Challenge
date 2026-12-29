# Number of Recent Calls

## Direct approach

Save every timestamp and count all qualifying entries per call. This takes O(m) time per query and O(m) space after m calls.

## Optimal approach and interview explanation

The queue holds exactly the calls in the current interval in chronological order. Expired calls form a prefix, so checking only the front is enough. Each timestamp enters once and is removed at most once.

## Dry run

At 10 keep [10]. At 3010 the lower bound is 10, so keep [10,3010]. At 3011 evict 10 and keep [3010,3011].

## Complexity

Amortized O(1) time per call, O(w) worst-case time for a single eviction burst, and O(w) space for peak window occupancy w (at most 3001 distinct integer timestamps).

## Common mistake

Evicting a timestamp equal to the lower bound loses a valid call.

## Shift the clock

Calls at 1, 3001 and 3002 return 1, 2 and 2. Shifting all three timestamps by 500 preserves those answers.

The window depends only on differences. A gap of exactly 3000 keeps the old call. A gap of 3001 removes it. Two separate counters also expose accidental shared state.

See [PropertyTest.java](PropertyTest.java) for the executable check.
