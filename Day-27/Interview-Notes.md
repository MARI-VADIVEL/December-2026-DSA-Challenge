# Bit manipulation interview notes

## XOR cancellation

In [6, 3, 6], the running XOR goes from 0 to 6 to 5 to 3. Equal values cancel because x ^ x is zero. Reordering never changes the result. This identifies a single unpaired value when all other frequencies are even. Two unpaired values leave their XOR, which need not appear in the input.

## Shift boundaries in Java 17

Use (x >>> i) & 1 to read bit i for 0 through 31. For x = -2, shifting right by 31 with >>> gives 1, while >> gives -1. A loop that waits for zero using >> can therefore run forever on negative inputs.

Use 1L << i when a positive mask needs bit 31. Java masks int shift distances to five bits, so 1 << 32 equals 1. Check the width before building a mask.

## Subset revision

For [a,b,c], mask 5 is binary 101 and selects a and c. Mask zero selects nothing. A scan of all n bit positions for each subset takes O(n × 2^n) time. Streaming one subset needs O(n) temporary space. Storing every subset also stores n × 2^(n-1) element references for n ≥ 1.
