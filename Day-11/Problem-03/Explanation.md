# Dota2 Senate

## Direct approach

Repeatedly walk a mutable seating list to find the next opponent. Up to O(n²) time and O(n) space for a simulation.

## Optimal approach and interview explanation

Banning the earliest opposing turn delays the next hostile action as much as possible. Compare the earliest turns of each party, eliminate the later one, and requeue the earlier at its old time plus n. One senator leaves each comparison, so there are at most n−1 comparisons.

## Dry run

Dire has [0], Radiant [1,2]. Turn 0 bans 1 and Dire returns at 3. Radiant 2 bans 3. Only Radiant remains.

## Complexity

O(n) time and O(n) space.

## Common mistake

Requeue the survivor after a full round. Reusing its original time lets it act too early.

## Swap party labels

In `RDD`, R removes the first D. The remaining D acts before R returns. Swapping labels gives `DRR`, with the opposite winner.

Turn order depends on positions. Swapping labels exchanges the two queues at every step. This catches code that chooses a fixed party when both groups survive a round.

See [PropertyTest.java](PropertyTest.java) for the executable check.
