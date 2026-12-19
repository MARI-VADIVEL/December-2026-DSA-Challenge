# Parallel Courses III

## First approach

Enumerate every source-to-sink path and take the largest sum of durations. A DAG can have exponentially many paths. With P such paths, O(VP+V+E) time and O(V+E) space suffice.

## Algorithm and correctness

Initialize each finish time to its own duration. For every edge u → v, maximize finish[v] with finish[u] + duration[v]. The last prerequisite to finish sets the earliest start, and unlimited parallel capacity makes that bound attainable. Take the largest finish over all vertices.

## Dry run

Courses 1 and 2 finish at months 4 and 2. Their proposals for course 3 are 7 and 5. The larger wins; course 3 finishes at month 7.

## Complexity

O(V+E) time and O(V+E) auxiliary space. E counts edges and V counts vertices.

## Interview rehearsal

Explain why the duration sum along the critical path is both a lower bound and an achievable schedule.

**Common mistake** · Adding all prerequisite durations assumes serial execution. The largest possible path sum, 500 million, fits in Java int.
