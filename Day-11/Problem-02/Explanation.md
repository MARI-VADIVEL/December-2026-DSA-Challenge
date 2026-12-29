# Design Circular Queue

## Direct approach

Shift all surviving values after each deletion. Deletion costs O(k) time in a full queue and storage is O(k).

## Optimal approach and interview explanation

Logical position j lives at (head+j) modulo capacity. Appending writes exactly after the last element. Removing advances head without moving data. Size distinguishes the empty and full states even when the next write position equals head.

## Dry run

Slots [4,9], head=0, size=2. Remove 4: head=1, size=1. Insert 7 at slot 0. Traversing from head gives 9 then 7.

## Complexity

O(1) time per operation and O(k) allocated space.

## Common mistake

Compute the rear from head+size−1 only after checking that the queue contains a value.

## Vary the physical head

A capacity-three queue holding `[4,5,6]` may occupy slots `[6,4,5]` when the head is 1. The rear is at slot 0.

Enqueuing and removing a temporary value from an empty queue changes only the physical offset. Matching operations after this rotation must produce identical front and rear values, even across wraparound.

See [PropertyTest.java](PropertyTest.java) for the executable check.
