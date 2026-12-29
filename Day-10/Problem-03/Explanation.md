# Find the Most Competitive Subsequence

## Direct solution

Enumerate all length-k subsequences and compare them. O(k × C(n,k)) time for combination generation and comparison, O(k) working space.

## Optimal algorithm and interview explanation

Replacing a larger trailing choice with the current smaller one improves the earliest affected position. Make that exchange only when the remaining input can still fill the result. Equal values favor the earlier occurrence, which keeps more future choices available.

## Dry run

Take 5, replace it with 2, then append 4. At 1 drop 4. Dropping 2 as well would leave only two inputs for three slots. Append 1, then 3.

## Complexity

O(n) time. The returned array doubles as a stack, using O(k) output space and O(1) extra working space.

## Common mistake

Include the current index in the remaining count. Dropping equal values can waste a slot needed later.

## Preserve the first difference

For `[5,2,2,4]` and k=3, removing 5 gives `[2,2,4]`. Raising each value v to 3v+1 gives `[7,7,13]` for those same positions.

A strictly increasing transformation preserves ties and the order of the first unequal elements. The optimal value sequence therefore transforms element by element for every legal k.

See [PropertyTest.java](PropertyTest.java) for the executable check.
