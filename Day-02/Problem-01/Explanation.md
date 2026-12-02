# Check if All Characters Have Equal Number of Occurrences

## Starting approach

Count each distinct letter by rescanning the word. For d distinct letters that takes O(nd) time.

## Optimal algorithm

Count every letter in one pass. Use the count of the first letter as the target. Ignore unused slots, because those letters never appeared.

## Dry run

aabbcc → a:2, b:2, c:2. Target 2. All positive counts match. For aab, b has count 1, so return false.

## Complexity

O(n + 26) time, O(26) = O(1) extra space.

## Interview explanation

A positive counter represents exactly one distinct letter in the word. Comparing those counters checks the whole condition.

## Common mistake

Comparing all 26 counters directly would reject words that leave some letters unused.
