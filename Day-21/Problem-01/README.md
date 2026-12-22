# 860. Lemonade Change

[LeetCode](https://leetcode.com/problems/lemonade-change/) · Easy · Prefer larger change denominations

Acceptance: learner confirmed December 22, 2026.


## Prompt and constraints
Each lemonade costs 5; return whether exact change is possible in arrival order. 1–100000 bills, each 5, 10 or 20.

Example: [5,5,5,10,20]: balances (1,0),(2,0),(3,0),(2,1),(1,0), true.

<details><summary>Hint 1</summary>Identify the information needed to make the next local choice.</details>

<details><summary>Hint 2</summary>Track five and ten dollar bills; prefer ten plus five for a twenty.</details>

## AI-assisted reference
[Java solution](Solution.java) · [Explanation](Explanation.md) · [Boundary cases](Edge-Cases.md)
