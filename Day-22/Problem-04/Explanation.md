# Perfect Squares

Try every square as final term. dp[0]=0; 12 uses 4+4+4, 13 uses 4+9. O(n sqrt(n)) time O(n) space.

Interview check: explain why each dependency is computed before its consumer.

## From decision to recurrence

Let dp[x] be the minimum number of squares that sum to x, with dp[0] = 0. An optimal decomposition of positive x has some final square j*j. Removing it leaves x - j*j, whose best decomposition must also be optimal; otherwise replacing it gives a smaller solution for x. Conversely, appending j*j to an optimal decomposition of the smaller value produces a feasible solution for x.

For x = 13, candidates from 1, 4 and 9 are 1+dp[12] = 4, 1+dp[9] = 2 and 1+dp[4] = 2. The minimum is two. Initializing dp[x] to x is valid because x copies of 1 always work.

The BFS oracle subtracts one square per edge and finds the minimum number of edges to zero. It checks the recurrence via a distinct algorithm.
