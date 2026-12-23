# 198. House Robber

[LeetCode](https://leetcode.com/problems/house-robber/) · Medium

Maximize sum of nonadjacent houses. 1<=length<=100, values 0..400.

<details><summary>Hint 1</summary>Define a state for a prefix or suffix and its base case.</details>

<details><summary>Hint 2</summary>Best prefix is max(skip, take plus best two positions back). [2,7,9,3,1] gives 2,7,11,11,12. O(n) time O(1) space.</details>

AI-assisted reference: [Solution](Solution.java) · [Explanation](Explanation.md) · [Edge tests](EdgeTest.java).

Acceptance: learner confirmed December 23.
