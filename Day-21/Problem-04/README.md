# 452. Minimum Number of Arrows to Burst Balloons

[LeetCode](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/) · Medium · Earliest interval endpoint

Acceptance: learner confirmed December 22, 2026.


## Prompt and constraints
Each closed interval is a balloon; minimize vertical arrows hitting all intervals. 1–100000 intervals, signed 32-bit endpoints, start < end.

Example: [[10,16],[2,8],[1,6],[7,12]]: shoot at 6 and 12, answer 2.

<details><summary>Hint 1</summary>Identify the information needed to make the next local choice.</details>

<details><summary>Hint 2</summary>Sort by right endpoint and shoot at the earliest endpoint not already covered.</details>

## AI-assisted reference
[Java solution](Solution.java) · [Explanation](Explanation.md) · [Boundary cases](Edge-Cases.md)
