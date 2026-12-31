# Find Median from Data Stream

## Baseline

Maintain a sorted array list. Binary search locates an insertion point, but shifting elements costs O(n) per insertion. Median queries take O(1) and storage O(n).

## Interview explanation and correctness

Partition the stream so every lower value is at most every upper value. Insert on the proper side, then move a boundary element if sizes differ too much. The order survives the move. The maximum of the lower half is the odd median. With equal sizes, the two heap roots are the middle pair.

## Dry run

Add 5 to lower. Add 1 to lower, then move 5 to upper. Roots 1 and 5 average to 3. Add 9 to upper and move 5 back to lower. The new odd median is 5.

## Complexity

O(log(n+1)) per insertion, O(1) per median and O(n) storage after n values. For values restricted to 0–100, a 101-bin histogram gives constant insertion and a bounded scan for both middle ranks.

## Common mistake

Integer division truncates a half. Rebalancing sizes alone cannot fix sending new values to the wrong side.

## Interview check — median reflection

The median of [−4,1,2,8] is 1.5. Negating all entries gives −1.5.

Negation reverses sorted order. The center element changes sign for odd lengths, and the two middle elements trade places and change sign for even lengths.

[Executable checks](PropertyTest.java) are included in the daily test runner.
