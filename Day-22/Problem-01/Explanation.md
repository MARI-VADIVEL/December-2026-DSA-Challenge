# Get Maximum in Generated Array

Earlier indices determine each entry; scan in increasing order. For n=7 the array is 0,1,1,2,1,3,2,3. O(n) time and space.

Interview check: explain why each dependency is computed before its consumer.

## Base cases and index bounds

a[0] = 0, a[1] = 1 (when n >= 1). For even i = 2k, a[i] = a[k]. For odd i = 2k + 1 >= 3, a[i] = a[k] + a[k+1]. Both dependencies have smaller indices than i; the odd dependency is safe precisely because the loop starts at i = 2. Return 0 immediately when n = 0 so index 1 is never accessed in an array of length 1.

Trace n = 5: a[2] = 1, a[3] = 1 + 1 = 2, a[4] = 1, a[5] = 1 + 2 = 3. Track the maximum as each entry is filled; the last entry is not necessarily the largest.

The recursive oracle computes each individual sequence value directly without the iterative table.
