# #207 Course Schedule

[Medium · LeetCode](https://leetcode.com/problems/course-schedule/) · Detect prerequisite cycles · 30 minutes

Decide whether it is possible to finish every course. A pair [a,b] means b must finish before a.

**Constraints**  1–2000 courses numbered from zero and up to 5000 unique prerequisite pairs.

**Example**  `3, [[1,0],[2,1],[1,2]] → false`

<details><summary>Hint 1</summary>

Which courses can you take immediately?

</details>

<details><summary>Hint 2</summary>

Each finished course removes one prerequisite from each dependent.

</details>

<details><summary>Hint 3</summary>

Count how many courses leave the queue.

</details>

After your attempt · [Walkthrough](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Edge cases](TestCases.md)
