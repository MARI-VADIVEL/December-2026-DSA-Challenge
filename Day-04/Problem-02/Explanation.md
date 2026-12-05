# Find the K-Beauty of a Number

## Starting approach

Convert to a string and parse each window independently in O(dk) time with O(d) storage for d digits.

## Optimal approach and interview explanation

Read windows from right to left. A remainder modulo 10ᵏ gives exactly the desired numeric value, including windows starting with zero. Divide the remaining prefix by 10 to shift. Stop when fewer than k digits remain.

## Dry run

The windows in reverse order are 12, 01, 20, 12. Both occurrences of 12 divide 12012 and 01 contributes as 1. The 20 fails.

## Complexity

O(d) time and O(1) extra space.

## Common mistake

Skip a zero divisor. Use long for 10ᵏ because k can be 10.
