# Reverse Prefix of Word

## Starting approach

Prepend each prefix character to a new string. Repeated copying can take quadratic time.

## Algorithm and interview explanation

Find the first match, then swap the two ends of the prefix and move inward. Each swap puts both characters in their final positions.

## Dry run

In abac the first b is at index 1. Swap positions 0 and 1 to obtain baac. The pointers cross, leaving ac untouched.

## Complexity

O(n) time and O(n) working storage for the mutable character array.

## Common mistake

Using the last occurrence reverses too much.
