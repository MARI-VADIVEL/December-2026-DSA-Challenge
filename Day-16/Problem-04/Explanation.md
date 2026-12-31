# Find K Pairs with Smallest Sums

## Baseline

Materialize all m·n pairs and sort by sum. This takes O(mn log(mn+1)) time and O(mn) storage.

## Interview explanation and correctness

Each fixed first index yields a sorted row of pair sums. The least unused sum in an active row is at its head. Popping the smallest head and advancing its row preserves that invariant. Rows beyond the first k have at least k first-column sums no greater than their minimum, so ties can be resolved inside the active rows.

## Dry run

Initial heads have sums 3, 9 and 13. Pop 3 and advance row 0 to sum 5. Pop 5 and advance to 7. Pop 7 to finish.

## Complexity

For r = min(k,m), O((k+r) log(r+1)) time, O(r) auxiliary space and O(k) output.

## Common mistake

Deduplicating value pairs loses distinct index pairs. Comparing sums by subtraction can overflow an int.

## Interview check — pair sums with ties

For [1,2] and [3,4], pair sums are 4,5,5,6. Either pair worth 5 may come second.

Sorting all small Cartesian sums provides a reference independent of heap ordering. Compare the whole selected multiset so ties count with their multiplicity.

[Executable checks](PropertyTest.java) are included in the daily test runner.
