# Elimination Game

## Baseline

Build a fresh list each round by walking in the current direction, keeping every second element and restoring index order. Geometric shrinking costs O(n) time and O(n) space.

## Algorithm and correctness

The first pass leaves the even labels 2,4,…,2m where m = floor(n/2). On labels 1…m, the next pass begins at the right. Reflection maps survivor f(m) of a left-first game to m+1−f(m). Scale that label by two. A one-element list survives unchanged.

## Dry run

f(1)=1. Then f(2)=2×(2−1)=2, f(4)=2×(3−2)=2, and f(9)=2×(5−2)=6. The actual rows are [2,4,6,8], [2,6], [6].

## Complexity

O(log n) time and O(log n) call stack. Tracking the head, spacing and direction iteratively uses O(1) space.

## Interview revision

Show why reflecting the list converts the next sweep into the same smaller problem.

**Common mistake**　Reflection on one-based labels uses m+1−i. With odd n, round down when computing m.

## Interview check — elimination symmetry

Both 8 and 9 leave [2,4,6,8] after the first pass. Right-to-left elimination on those four values leaves 6.

After halving the labels, reflecting a list of length m maps survivor j to m+1−j. Doubling restores the even labels. An extra odd tail vanishes immediately.

[Run the example family](PropertyTest.java) with the daily test runner.
