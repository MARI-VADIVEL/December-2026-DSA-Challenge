# Minimum Number of Steps to Make Two Strings Anagram

## Starting approach

Sort both strings and use two indices to count unmatched copies in O(n log n) time.

## Optimal algorithm

Add counts from s and subtract counts from t. Sum positive balances. Equal lengths ensure every missing letter can replace one surplus letter.

## Dry run

s=aabb, t=abcc. Differences are a:+1, b:+1, c:-2. Replacing both copies of c fills the two deficits.

## Complexity

O(n) time and O(1) auxiliary space.

## Interview explanation

Every positive deficit requires a replacement. Replacing one surplus with one missing letter achieves that lower bound.

## Common mistake

Summing absolute differences counts both the missing copy and its replacement source.
