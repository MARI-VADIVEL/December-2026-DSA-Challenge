# 45. Jump Game II

[LeetCode](https://leetcode.com/problems/jump-game-ii/) · Medium · Greedy BFS layers

Acceptance: learner confirmed December 22, 2026.


## Prompt and constraints
Find the minimum jumps to the last index, guaranteed reachable. 1–10000 elements, values 0–1000.

Example: [2,3,1,1,4]: at i=0 end becomes 2, jumps=1; at i=2 end becomes 4, jumps=2.

<details><summary>Hint 1</summary>Identify the information needed to make the next local choice.</details>

<details><summary>Hint 2</summary>Treat reachable ranges as BFS layers; increment jumps only at the current layer boundary.</details>

## AI-assisted reference
[Java solution](Solution.java) · [Explanation](Explanation.md) · [Boundary cases](Edge-Cases.md)
