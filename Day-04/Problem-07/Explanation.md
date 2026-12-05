# Count Subarrays With Score Less Than K

## Starting approach

Enumerate starts and extend the sum for every end in O(n²) time and O(1) space.

## Optimal approach and interview explanation

Positive values make both the sum and length decrease on removal. Once the earliest valid start is found, all later starts through right qualify. Previously discarded starts stay invalid when the right edge grows. Add the number of valid starts.

## Dry run

At 2 add 1. At 1 the pair scores 6, so add 2. Appending 3 gives score 18. Drop 2; [1,3] scores exactly 8, so drop 1 as well. Add 1 for [3]. Total is 4.

## Complexity

O(n) time and O(1) extra space. The largest possible score is 10¹⁵ and fits in long.

## Common mistake

Equality fails the strict bound. Use long for both the score calculation and the answer.
