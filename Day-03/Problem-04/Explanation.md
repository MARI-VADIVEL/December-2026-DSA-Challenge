# Sentence Similarity III

## Starting approach

Try each insertion boundary and compare the remaining words each time, requiring up to quadratic work.

## Algorithm and interview explanation

Split into words. Count matching prefix words and then match a suffix without reusing a prefix word. Covering the shorter sentence leaves a single contiguous insertion in the longer one.

## Dry run

Match we from the left. Match today then code from the right. All three shorter words are covered. Only can remains in the longer sentence.

## Complexity

O(n+m) time and O(n+m) space for tokenized sentences measured in characters.

## Common mistake

A subsequence test allows separate insertions in multiple gaps.
