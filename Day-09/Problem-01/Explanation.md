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

## Insert a neutral pair

In `abBAz`, deleting `bB` exposes `aA`, leaving `z`. A single pass that skips both pairs only when they are originally adjacent would leave `aAz`.

An inserted opposite-case pair can always cancel first. If either letter cancels with a neighbor instead, the surviving letter has the same case and value as that neighbor. The reduced string is unchanged.

See [PropertyTest.java](PropertyTest.java) for the executable check.
