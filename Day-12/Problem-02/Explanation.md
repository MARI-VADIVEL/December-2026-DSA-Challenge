# Pow(x, n)

## Baseline

Repeated multiplication takes O(|n|) time and O(1) space. For negative n, use the reciprocal base.

## Algorithm and correctness

Write e = 2q + r. Squaring base^q accounts for 2q factors. One extra base accounts for r = 1. The identity at e = 0 anchors the recurrence. Widen n before negation so the minimum int has a representable magnitude.

## Dry run

For 2^−3 use base 0.5. Exponents descend 3 → 1 → 0. Return 1, then 0.5, then 0.5² × 0.5 = 0.125.

## Complexity

O(log(|n|+2)) time and stack space. A loop can accumulate selected squares in constant space.

## Interview revision

Derive the odd-exponent case aloud and explain why widening must happen before negation.

**Common mistake**　Computing both half powers independently repeats the recursion. Negating Integer.MIN_VALUE as an int overflows.
