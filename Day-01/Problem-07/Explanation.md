# Naming a Company

## Starting approach

Enumerate ordered pairs, form both words, and look them up in a set in O(n²L) expected time for maximum word length L.

## Optimized approach

Bucket suffixes by initial. For buckets A and B let c be their intersection size. Only suffixes exclusive to their own bucket qualify, giving 2 × (|A|-c) × (|B|-c) ordered names. Sum over unordered initial pairs.

## Dry run

["ax","ay","by","bz"]: A={x,y}, B={y,z}. Shared suffix y rules out ay and by. Swap ax and bz to produce bx and az. The two orders give 2.

## Complexity

For alphabet size K=26, O(nL + KnL + K²) expected time and O(nL + K) auxiliary space. With fixed K this is expected O(nL).

## Interview explanation

A shared suffix would recreate a listed word. Choosing one exclusive suffix on each side guarantees both new words are absent.

## Common mistake

Use long multiplication and remember that reversed order is distinct.

## Trace exercise

For [ax,ay,bx,bz,cw], sum the three contributions to obtain 10.

| initial pair | shared suffixes | exclusive counts | ordered choices |
|---|---|---|---|
| a,b | x | 1 and 1 | 2 |
| a,c | none | 2 and 1 | 4 |
| b,c | none | 2 and 1 | 4 |
