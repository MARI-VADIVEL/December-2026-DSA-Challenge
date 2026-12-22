# Deadline greedy

Sort by deadline. Add each duration to a max heap; if total exceeds the deadline, remove the longest. This preserves the smallest total duration among maximum-cardinality feasible selections for the processed prefix.

Example: [[5,5],[4,6],[2,6]]: take 5, replace with 4, then add 2. Answer 2.

Time O(n log n), space O(n).
