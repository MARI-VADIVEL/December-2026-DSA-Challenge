# Decode Ways

Count valid one-digit and two-digit endings. For 226 prefix counts 1,2,3. O(n) time O(1) space.

Interview check: explain why each dependency is computed before its consumer.

## Prefix counts

Let ways[k] count decodings of the first k characters. The empty prefix has one valid decoding, ways[0] = 1, so a valid first pair can contribute once. Add ways[k-1] only when the last digit is 1–9. Add ways[k-2] only when the last two digits form 10–26. Every decoding ends in exactly one of these two cases.

For "11106", the counts for prefix lengths 0 through 5 are 1, 1, 2, 3, 2, 2. At the zero, only the pair 10 contributes. The final 6 can stand alone, but 06 is invalid.

Common mistake: treating any two-digit-looking substring as valid without checking its leading zero. The recursive oracle independently explores only legal one- and two-digit tokens.
