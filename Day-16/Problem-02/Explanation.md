# Seat Reservation Manager

## Baseline

A boolean array with a scan from seat 1 costs O(n) per reserve and O(n) storage.

## Interview explanation and correctness

Every released seat was handed out previously, so it is below next. If any released seats exist, the heap root is the smallest available seat overall. Otherwise next is the first unused seat. Valid calls ensure next never allocates beyond capacity.

## Dry run

After reserving 1 and 2, next is 3. Releasing 1 puts it in the heap. Reserve removes 1. The following reserve takes 3.

## Complexity

Initialization and fresh allocations cost O(1). With r returned seats, a release or recycled reservation costs O(log(r+2)). Peak storage is O(1 + maximum simultaneous returned seats).

## Common mistake

Using a FIFO queue recycles in release order, which may differ from numeric order.

## Interview check — seat reuse order

Reserve all five seats and release 5,3,1. The next three reservations must return 1,3,5.

The available set determines the next seat. Reversing release order distinguishes smallest-first allocation from a queue. A second release cycle checks state reuse.

[Executable checks](PropertyTest.java) are included in the daily test runner.
