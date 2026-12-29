# Validate Stack Sequences

## Direct approach

Enumerate legal push/pop choices using backtracking. A loose bound is O(4ⁿ) time with O(n) working space using reversible operations.

## Stack algorithm and interview explanation

If the top is the next requested value, it can be popped immediately. Pushing another unique value first would bury it. Reuse consumed positions in pushed as the stack. Its size never exceeds the number of input values already read, so future inputs are safe. This version modifies pushed.

## Dry run

Push 1, then 2. Pop 2. Push 3. Pop 3 and then 1. All three requested values were produced.

## Complexity

O(n) time and O(1) auxiliary space when the input array may be reused. To preserve it, use a separate O(n) stack.

## Common mistake

Pop in a loop. A single push can unlock several requested values.

## Separate identity from ordering

Push `1,2,3` and request `3,1,2`. After popping 3, the top is 2. The buried 1 cannot be reached without violating the requested sequence.

Any one-to-one renaming preserves every equality test. The implementation reuses the push array, so pass a fresh copy when comparing two requests.

See [PropertyTest.java](PropertyTest.java) for the executable check.
