# Satisfiability of Equality Equations

## First approach

Compute transitive closure on the 26-letter equality matrix, then check each inequality. With alphabet size A and Q expressions, O(A³+Q) time and O(A²) space.

## Union Find

The first pass constructs exactly the equality classes. An inequality within one class is impossible. Otherwise assign a distinct integer to each class; this satisfies every constraint simultaneously.

## Dry run

Join a with b, then b with c. Revisit a!=c: the two letters have the same root, so return false.

## Complexity

O(A + Q α(A)) amortized, linear for A=26 time and O(A), constant for A=26 auxiliary space. α is the inverse Ackermann function.

## Interview rehearsal

Construct a satisfying assignment from roots to prove the positive case.

**Common mistake** · Treating a!=b and b!=c as evidence that a!=c is invalid.
