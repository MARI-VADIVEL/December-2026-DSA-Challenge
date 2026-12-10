# Make The String Great

## Direct approach

Repeatedly find and erase one pair. Rebuilding the string can cost O(n²) time and O(n) temporary space.

## Stack algorithm and interview explanation

After each character the builder contains the reduced prefix. If its last letter cancels the incoming letter, removing that last letter leaves an already reduced prefix. Otherwise appending the new letter preserves the rule.

## Dry run

a → ab → a (B cancels b) → empty (A cancels a) → x.

## Complexity

O(n) time and O(n) auxiliary space.

## Common mistake

Equal letters with the same case must survive.
