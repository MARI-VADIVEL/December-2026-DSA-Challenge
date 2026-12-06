# Contiguous Array

## Starting approach

Extend from each start and track the balance: O(n²) time and O(1) space.

## Algorithm and interview explanation

Index each balance by its earliest position. When the balance repeats, subtracting the earliest position gives the longest balanced suffix ending here. Seed balance zero at index −1. An offset array handles balances from −n to n.

## Dry run

Balances after each item are −1, −2, −1, −2, −1. The first −1 appeared at index 0. At index 4 the distance is 4, covering [0,1,0,1].

## Time and space

O(n) time and O(n) auxiliary space.

## Common mistake

Overwriting the earliest index loses longer ranges. Keep a distinct unseen sentinel.
