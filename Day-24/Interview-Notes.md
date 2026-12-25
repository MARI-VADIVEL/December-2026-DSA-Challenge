# Interview notes

Record the invariant or recurrence, explain correctness, give time and space costs, and describe one boundary case.

## Knapsack and subset DP revision

- For 0/1 selection, define dp[s] as a reachable total using the items processed so far. Initialize dp[0] to true. For each positive weight w, update sums from the target down to w; dp[s-w] then refers to the previous item set.
- Ascending sums can reuse the current item. Use that order only when the recurrence intends unlimited reuse.
- A counting state starts with one way to form the empty sum; an unreachable maximum-length state requires a sentinel distinct from a valid length of zero. Update only from a reachable predecessor.
- With two resource limits or a resource limit and a minimum reward, define both axes clearly. Cap the minimum-reward axis when counts for all larger rewards can share the same state.
- Space is proportional to the state table. Time is the number of items multiplied by the number of states visited for each. Explain why the loop order respects dependencies before giving a bound.

## Worked selection trace

Weights 2 and 3, target 4. Initially only sum 0 is reachable. Descending updates for weight 2 mark sum 2 and cannot mark sum 4. After processing weight 3, the reachable totals at most 4 are 0, 2 and 3. Ascending updates on weight 2 would reach 4 by using that weight twice.

Interview prompt: change the state from feasibility to number of selections. Explain why an item with weight zero must still be processed exactly once in a 0/1 model, and why an empty selection contributes one way at total zero.
