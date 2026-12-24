# Deadline greedy

Sort by deadline. Add each duration to a max heap; if total exceeds the deadline, remove the longest. This preserves the smallest total duration among maximum-cardinality feasible selections for the processed prefix.

Example: [[5,5],[4,6],[2,6]]: take 5, replace with 4, then add 2. Answer 2.

Time O(n log n), space O(n).

## Why the longest duration is removed

Courses are considered by nondecreasing deadline. The max heap stores durations of a feasible selected schedule, and `time` is their sum. Adding the next course at the end maintains earlier deadlines. If the new sum exceeds its deadline, the longest duration is at least the newly added duration; removing it reduces the sum to no more than the previous feasible sum. Removing an earlier course can only make other finish times earlier.

For the overloaded selection, removing the longest leaves the most remaining time among all single-course deletions, without reducing the number of retained courses relative to another deletion. This is the exchange choice used by the deadline-sorted algorithm. Do not remove the course with the latest deadline merely because it was encountered last.

The independent oracle tries all feasible orders on small inputs, including equal deadlines and individually infeasible courses.
