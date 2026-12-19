# Destination City

## First approach

Compare each arrival with every departure. O(E²) time and O(1) extra space with bounded names.

## Algorithm and correctness

Put departures in a hash set. Along a chain every city except its last has a next leg. The unique arrival absent from the set is the answer.

## Dry run

The departure set is {B,A}. The first arrival C is absent, so return C even though the last listed leg ends in B.

## Complexity

O(E) expected time and O(E) auxiliary space. E counts edges and V counts vertices.

## Interview rehearsal

Why can you ignore the order in which legs were supplied?

**Common mistake** · Returning the destination of the last input pair fails for shuffled legs.
