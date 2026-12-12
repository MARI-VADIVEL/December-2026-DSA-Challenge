# Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit

## Direct approach

Extend every start while tracking a running maximum and minimum. O(n²) time and O(1) extra space.

## Optimal approach and interview explanation

Store indices in increasing time order, with decreasing values for maxima and increasing values for minima. A newer, more extreme value dominates the older one and expires later. After each addition, move the left edge only as far as required. This leaves the longest valid suffix at that right endpoint.

## Dry run

The first three values span 4−2=2, so best=3. Adding 5 makes the span 3. Removing 4 and then both 2s restores validity at [5]. Best stays 3.

## Complexity

O(n) time and O(w) auxiliary space for the peak active window size w, up to O(n). Each index enters and leaves each deque at most once.

## Common mistake

An equal extreme may outlive its earlier copy. Store indices so expiration is unambiguous.
