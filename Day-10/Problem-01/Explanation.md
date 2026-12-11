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
