# House Robber

Best prefix is max(skip, take plus best two positions back). [2,7,9,3,1] gives 2,7,11,11,12. O(n) time O(1) space.

Interview check: explain why each dependency is computed before its consumer.

## State, transition and update order

Let best[k] be the maximum amount from the first k houses. Set best[0] = 0 and best[1] = nums[0]. For k >= 2, either skip house k-1 and retain best[k-1], or take it and add nums[k-1] to best[k-2]. These are exhaustive and mutually exclusive cases, and both use feasible earlier solutions.

At the start of an iteration, cur holds the best value for the processed prefix and prev holds the best value one position earlier (zero before the first house). Calculate next before replacing either variable.

For [2,1,1,2], the rolling pairs (prev,cur) are (0,2), (2,2), (2,3), (3,4). The answer uses both ends; this is not the circular House Robber variant.

The subset oracle enumerates masks and excludes adjacent set bits.
