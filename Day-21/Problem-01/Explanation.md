# Lemonade Change

Track five and ten dollar bills; prefer ten plus five for a twenty.

## Dry run
[5,5,5,10,20]: balances (1,0),(2,0),(3,0),(2,1),(1,0), true.

## Complexity
O(n) time, O(1) space.

## Greedy invariant and exchange argument

After every successful transaction, `five` and `ten` count exactly the usable bills in the register. Twenty-dollar bills cannot contribute to any later change. When a customer pays 20, a ten and a five produce the same 15 dollars as three fives, but preserve two additional fives at the cost of one ten. Those extra fives can cover future 5-dollar change; together they can replace a ten for a future 15-dollar change. Thus spending the ten first never reduces future options.

The independent oracle explores both valid ways of making 15 dollars, while the production reference takes only the dominant greedy choice.

Common mistake: testing the total value of the drawer instead of whether exact change is possible.
