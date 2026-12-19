# #1557 Minimum Number of Vertices to Reach All Nodes

[Medium · LeetCode](https://leetcode.com/problems/minimum-number-of-vertices-to-reach-all-nodes/) · Find DAG sources · 30 minutes

Choose the fewest starting vertices whose directed paths cover a DAG. A chosen vertex covers itself.

**Constraints**  2–100,000 vertices numbered from zero. Between 1 and 100,000 distinct edges. Any output order is valid.

**Example**  `n=5, edges=[[0,2],[1,2],[2,3]] → [0,1,4]`

<details><summary>Hint 1</summary>

Can another vertex reach a vertex without incoming edges?

</details>

<details><summary>Hint 2</summary>

Is an isolated vertex a required start?

</details>

<details><summary>Hint 3</summary>

Mark every edge destination and return all unmarked vertices.

</details>

After your attempt · [Walkthrough](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Edge cases](TestCases.md)
