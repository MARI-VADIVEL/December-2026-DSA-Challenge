# Sliding Window Maximum

## Direct approach

Scan each window for its maximum. O((n−k+1)k) time and O(1) auxiliary space besides the output.

## Optimal approach and interview explanation

The deque contains live maximum candidates in increasing index order and strictly decreasing value order. The front is the greatest value. A new equal or larger value safely replaces an older candidate because it survives in every future window that could still contain the older one.

## Dry run

Store indices [0,1] for [4,1] and emit 4. At index 2 expire 0, pop 1, append 2 and emit 3. At index 3 replace the older equal 3 and emit 3. Append 4 behind 3 and emit 3 again.

## Complexity

O(n) time and O(k) auxiliary space plus O(n−k+1) output space. Each index is pushed once and popped at most once.

## Common mistake

Emit the first answer at right=k−1. At right=k, index zero has expired.
