# #2290 Minimum Obstacle Removal to Reach Corner

[Hard · LeetCode](https://leetcode.com/problems/minimum-obstacle-removal-to-reach-corner/) · 0–1 BFS · 45 minutes

Move in four directions from the upper-left to the lower-right. Entering an obstacle costs one removal; entering an empty cell costs zero. Minimize removals.

**Constraints**  A binary rectangular grid with 2–100,000 cells. Both endpoints are clear.

**Example**  `[[0,1,0],[0,1,0],[0,0,0]] → 0`

<details><summary>Hint 1</summary>

Is the shortest path in steps always cheapest?

</details>

<details><summary>Hint 2</summary>

A zero-cost move should be processed before a move that adds one.

</details>

<details><summary>Hint 3</summary>

Use the two ends of a deque to retain distance order.

</details>

After your attempt · [Explanation](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
