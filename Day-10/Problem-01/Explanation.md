# Final Prices With a Special Discount in a Shop

## Direct solution

Scan right from every index to its first qualifying price. O(n²) time, O(1) working space besides the result.

## Optimal algorithm and interview explanation

The stack holds unresolved indices in strictly increasing price order. A new price qualifies for a suffix of the stack. For each popped item, every intervening price already failed to qualify, so this is the first discount. Each index enters and leaves at most once.

## Dry run

Push 7. The first 4 discounts 7 to 3. The second 4 discounts the first 4 to zero. The 6 settles neither remaining item, so they keep prices 4 and 6.

## Complexity

O(n) time and O(n) auxiliary space, plus the output.

## Common mistake

An equal price qualifies. Compare original prices when resolving indices.

## Translate all prices

For `[8,4,6]`, the result is `[4,4,6]`. Adding 3 to every price gives `[11,7,9]` and result `[4,7,9]`.

A constant shift preserves the first qualifying index. Discounted values are differences, so the shift cancels. A price without a qualifying successor increases by the full shift.

See [PropertyTest.java](PropertyTest.java) for the executable check.
