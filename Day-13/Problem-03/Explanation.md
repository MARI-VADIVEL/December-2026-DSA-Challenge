# Letter Tile Possibilities

## Baseline

Permute tile indices at every length and store the resulting strings in a set. Repeated letters produce duplicate work and storing strings uses up to O(n·P) space for P distinct nonempty strings.

## Algorithm and correctness

Partition extensions by their first letter. A positive count makes that letter available exactly once as a branch. The branch contributes the one-letter extension plus every continuation. Restoring the count returns the inventory to its entry state.

## Dry run

With AAB, the A branch gives A, AA, AAB, AB, ABA (5). Restoring A allows the B branch to give B, BA, BAA (3). Total 8.

## Complexity

O(26·(P+1)) time for P distinct nonempty sequences and O(n+26) auxiliary space. For count-only optimization, process one distinct letter at a time: adding j identical tiles to a length-l string creates C(l+j,j) interleavings. With precomputed binomial coefficients this gives O(26·n²) time and O(n²) space without enumerating strings.

## Interview revision

Explain the +1 in the recurrence, then describe when counting by length saves work.

**Common mistake**　Counting only leaves misses shorter sequences. Treating identical tiles as separate branches overcounts.

## Interview check — tile sequence multiplicities

For AAB, the words without B are A and AA. Inserting B among zero, one or two copies of A gives another 1+2+3 words.

For n copies of A and one B, count n pure runs and sum j+1 insertion slots for j from zero through n. Renaming letters preserves the number of distinct sequences.

[Run the example family](PropertyTest.java) with the daily test runner.
