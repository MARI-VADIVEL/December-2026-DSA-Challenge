# Kth Largest Element in a Stream

## Baseline

Keep the stream in a list and sort after each insertion. For t values this takes O(t log t) time per query and O(t) storage.

## Interview explanation and correctness

Once full, the heap contains k largest occurrences. An incoming value at or below its minimum cannot raise the cutoff. A larger value replaces that minimum. The root therefore gives rank k after each addition.

## Dry run

Initially keep 1 and 4. The 7 replaces 1, making 4 the cutoff. The 3 and the next 4 both leave the cutoff at 4.

## Complexity

For n initial elements, O(n log(k+1)) construction, O(log(k+1)) worst-case per add and O(k) storage. Reading the cutoff costs O(1).

## Common mistake

A set drops duplicates. A max-heap of the retained values exposes the largest instead of rank k.

## Interview check — stream rank translation

With k=2 and values 4,4,1 the second largest is 4. Adding 10 to every value makes it 14.

Translation preserves rank and duplicates. Once the stream contains k elements, extending it cannot lower the kth largest. Both checks apply after every insertion.

[Executable checks](PropertyTest.java) are included in the daily test runner.
