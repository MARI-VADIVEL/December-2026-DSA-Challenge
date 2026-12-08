# 986. Interval List Intersections

[Practice on LeetCode](https://leetcode.com/problems/interval-list-intersections/) · Medium · 30 minutes · Two-pointer intersection

Return all nonempty intersections of two lists of closed intervals. Each list is already sorted and internally disjoint.

**Constraints** · Up to 1000 intervals per list; at least one list is nonempty. Endpoints are between 0 and 10⁹.

**Example** · [[1,4],[7,9]] and [[4,8]] → [[4,4],[7,8]]

<details><summary>Hint 1</summary>

The intersection begins at the greater start and ends at the smaller end.

</details>

<details><summary>Hint 2</summary>

After comparing two intervals, which one cannot intersect any later interval in the other list?

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
