# 1406. Stone Game III

[LeetCode](https://leetcode.com/problems/stone-game-iii/) · Hard

Players alternately take 1..3 stones from the front, maximizing score; return Alice, Bob or Tie. Length 1..50000, values -1000..1000.

<details><summary>Hint 1</summary>Define a state for a prefix or suffix and its base case.</details>

<details><summary>Hint 2</summary>dp[i] is current player advantage on suffix. Subtract opponent advantage after taking 1..3. [1,2,3,6] gives suffix advantages 6,9,11,0. O(n) time O(n) space.</details>

AI-assisted reference: [Solution](Solution.java) · [Explanation](Explanation.md) · [Edge tests](EdgeTest.java).

Acceptance: learner confirmed December 23.
