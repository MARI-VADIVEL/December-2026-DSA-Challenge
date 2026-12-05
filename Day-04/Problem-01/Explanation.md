# Minimum Recolors to Get K Consecutive Black Blocks

## Starting approach

Count whites separately in each k-block interval in O(nk) time and O(1) space.

## Optimal approach and interview explanation

Every possible run of length k is one window. Its white count is exactly its recoloring cost. Track the smallest cost after each full window.

## Dry run

WWB costs 2. Slide to WBB: a W leaves and a B enters, so the cost drops to 1. BBW also costs 1.

## Complexity

O(n) time and O(1) extra space.

## Common mistake

Scoring a partial window can produce a false zero.
