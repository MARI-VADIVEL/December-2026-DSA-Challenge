# Stone Game III

dp[i] is current player advantage on suffix. Subtract opponent advantage after taking 1..3. [1,2,3,6] gives suffix advantages 6,9,11,0. O(n) time O(n) space.

Interview check: explain why each dependency is computed before its consumer.

## Game-theoretic state

Let dp[i] equal the largest achievable difference (current player score minus the other player's score) starting at stone i. After taking k stones worth sum, the opponent becomes the current player on suffix i+k. Their best relative advantage is dp[i+k], so our advantage becomes sum - dp[i+k]. Maximize over k = 1, 2, 3 that stay in bounds.

Base dp[n] = 0; fill indices from n-1 down to zero. For [1,2,3,6], dp[4]=0, dp[3]=6, dp[2]=9, dp[1]=11 and dp[0]=0: tie. Negative stones make zero an invalid initial best for a nonempty suffix; use a very small sentinel instead.

The independent minimax test maximizes or minimizes Alice's absolute score on alternating turns. Comparing Alice's final score with the fixed total minus her score verifies the winner without using the suffix-difference recurrence.
