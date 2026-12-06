# Subarray Sums Divisible by K

## Starting approach

Extend a sum from every start and test divisibility: O(n²) time and O(1) space.

## Algorithm and interview explanation

Two prefixes with the same normalized remainder differ by a multiple of k. For each new remainder, count all its earlier occurrences before recording this one. The empty prefix has remainder zero.

## Dry run

Prefix remainders including the empty prefix are [0,2,1,2]. At the final 2, one earlier 2 contributes the range [2,1].

## Time and space

O(n+k) time including initialization and O(k) auxiliary space.

## Common mistake

Java % may return a negative remainder. Normalize it and count before incrementing the frequency.
