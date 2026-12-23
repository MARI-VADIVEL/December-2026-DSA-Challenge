# Stone Game III

dp[i] is current player advantage on suffix. Subtract opponent advantage after taking 1..3. [1,2,3,6] gives suffix advantages 6,9,11,0. O(n) time O(n) space.

Interview check: explain why each dependency is computed before its consumer.
