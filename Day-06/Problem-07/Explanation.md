# Find K-th Smallest Pair Distance

## Starting approach

Generate and sort all pair distances in O(n² log n) time and O(n²) space.

## Algorithm and interview explanation

After sorting, all qualifying partners for right form a suffix of the earlier indices. Advance left until the gap fits and add right−left. This counts each pair once. Binary search the smallest threshold whose count reaches k.

## Dry run

Range [0,6]. At distance 3 the partner counts are 0,1,2,1: four pairs, so high=3. At 1 only the equal pair qualifies, so low=2. At 2 the count is still one. Return 3.

## Complexity

O(n log n + n log(D+1)) time for D=max−min. The pair scan uses O(1) extra space. Allow O(n) auxiliary space for Java’s primitive-array sort implementation.

## Common mistake

A distance may occur many times. Testing count == k can skip the correct answer. Sorting reorders the input.
