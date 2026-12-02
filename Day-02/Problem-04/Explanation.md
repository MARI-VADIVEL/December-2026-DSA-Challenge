# Construct K Palindrome Strings

## Starting approach

Trying every partition and arrangement has exponential or worse growth.

## Optimal algorithm

Count odd frequencies. At least one center is required for each odd letter, and there cannot be more strings than letters. These bounds suffice: use the odd centers and mirrored pairs. A palindrome of length ≥2 can be split to raise the count by one (take its center out if its length is odd; for an even one, divide its letters into two palindromes with the outer pair as separate centers).

## Dry run

aabbc, k=3: counts 2,2,1 give one odd. Bounds 1 ≤ 3 ≤ 5 pass; a concrete arrangement is aa, bb, c.

## Complexity

O(n) time and O(1) extra space.

## Interview explanation

For an even palindrome, remove its two equal outer letters, put one at the center of the even remainder and leave the other alone. This increases the palindrome count by one.

## Common mistake

Accept the all-even case when k is valid. Reject k greater than the string length.
