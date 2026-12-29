# Longest Valid Parentheses

## Direct approach

Try each start, scan forward counting balance, and stop if balance goes negative. Record zero-balance lengths. O(n²) time and O(1) extra space.

## Stack algorithm and interview explanation

Keep unmatched opening indices above a boundary, initially −1. Pop for a close. If the stack becomes empty, that close is the new boundary. Otherwise the new top is the nearest obstacle before the longest valid suffix ending here. The maximum suffix length across all ends is the answer.

## Dry run

At 0 the unmatched close sets boundary 0. At 1 push, at 2 pop and get length 2. At 3 push, at 4 pop and get length 4. At 5 reset the boundary.

## Complexity

The stack takes O(n) time and O(n) auxiliary space. Two directional scans achieve O(n) time and O(1) auxiliary space (see CounterScan.java).

## Common mistake

Counting all matched pairs across an unmatched close incorrectly joins separate substrings.

## Mirror a valid region

Reverse `)()(()` and swap both bracket types to obtain `())()(`. Both have longest valid length 2. Reversing alone would change the nesting rule.

Matching pairs map to matching pairs in reverse order. Every valid substring has an equally long mirrored counterpart. Applying the transformation twice recovers the input, so neither maximum can exceed the other.

See [PropertyTest.java](PropertyTest.java) for the executable check.
