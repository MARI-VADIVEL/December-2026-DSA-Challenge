# #2050 Parallel Courses III

[Hard · LeetCode](https://leetcode.com/problems/parallel-courses-iii/) · Critical path in a DAG · 45 minutes

Courses run in parallel once their prerequisites finish. Compute the earliest month when all courses can finish.

**Constraints**  1–50,000 courses numbered from one, up to 50,000 distinct DAG edges [before,after]. Durations are 1–10,000 months. Parallel capacity is unlimited.

**Example**  `3, [[1,3],[2,3]], time=[4,2,3] → 7`

<details><summary>Hint 1</summary>

What determines the earliest start of a course with two prerequisites?

</details>

<details><summary>Hint 2</summary>

Track the greatest finish time reaching each dependent.

</details>

<details><summary>Hint 3</summary>

Process nodes in topological order so every predecessor has contributed before a course runs.

</details>

After your attempt · [Walkthrough](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Edge cases](TestCases.md)
