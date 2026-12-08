# 57. Insert Interval

[Practice on LeetCode](https://leetcode.com/problems/insert-interval/) · Medium · 30 minutes · Insert into sorted intervals

Insert one closed interval into an already sorted, disjoint list and merge any overlap. Return the resulting sorted intervals.

**Constraints** · 0–10000 existing intervals. All endpoints lie between 0 and 100000.

**Example** · [[1,2],[4,5],[8,9]], insert [2,7] → [[1,7],[8,9]]

<details><summary>Hint 1</summary>

Partition the input into intervals before, intersecting, and after the insertion.

</details>

<details><summary>Hint 2</summary>

Copy the first group, expand the inserted interval through all intersections, then copy the suffix.

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
