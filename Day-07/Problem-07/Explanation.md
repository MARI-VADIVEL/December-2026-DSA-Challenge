# Minimum Interval to Include Each Query

## Starting approach

Scan all n intervals for each of q query points in O(nq) time and O(1) extra space beyond results.

## Optimal approach and interview explanation

Sort intervals by start and query indices by value. At each point, add every newly eligible interval and remove expired heap tops. When the shortest candidate covers the query it is optimal; longer expired entries buried below it cannot change this answer. Store the result at the original query index.

## Dry run

Process 2 twice: [1,6] and [2,3] enter; length 2 wins both times. At 5 add [5,5], whose length 1 wins. At 7 all candidates expire. Restore the original order to obtain [1,2,−1,2].

## Time and space complexity

O(n log n + q log q + q) time and O(n+q) space. Each interval enters and leaves the heap at most once.

## Common mistake

Use end−start+1 for inclusive length and end < point for expiration. Sorting queries without their indices loses the required order.
