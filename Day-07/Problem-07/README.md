# 1851. Minimum Interval to Include Each Query

[Practice on LeetCode](https://leetcode.com/problems/minimum-interval-to-include-each-query/) · Hard · 45 minutes · Offline query sweep with a min-heap

For each query point, return the smallest inclusive length of an interval containing it. Return −1 if none covers the point. Preserve query order.

**Constraints** · 1–100000 intervals and queries. Endpoints and query values are between 1 and 10⁷.

**Example** · intervals=[[1,6],[2,3],[5,5]], queries=[5,2,7,2] → [1,2,-1,2]

<details><summary>Hint 1</summary>

What becomes permanent if you process query points in increasing order?

</details>

<details><summary>Hint 2</summary>

Add intervals by start. Rank candidates by length and discard expired intervals when they reach the top.

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
