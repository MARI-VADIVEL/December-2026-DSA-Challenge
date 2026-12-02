# Number of Ways to Divide a Long Corridor

## Starting approach

Enumerate candidate divider subsets and validate each section; the number of subsets is exponential.

## Optimal algorithm

Scan seats in order. For the third, fifth, and each later odd-numbered seat, multiply by its distance from the previous seat. This counts all available cuts between neighboring required pairs. A zero or odd seat total invalidates the layout.

## Dry run

SSPPSS: seats at 0,1,4,5. The first pair ends at 1 and the next begins at 4. Cut after index 1, 2 or 3, giving 3 ways.

## Complexity

O(n) time and O(1) auxiliary space.

## Interview explanation

Each section's pair of seats is forced by order. A divider choice in one gap is independent of choices in other gaps, so multiply.

## Common mistake

Use long before applying the modulus. One pair has one layout; no seats have zero layouts.
