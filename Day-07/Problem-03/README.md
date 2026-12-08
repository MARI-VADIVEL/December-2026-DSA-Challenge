# 56. Merge Intervals

[Practice on LeetCode](https://leetcode.com/problems/merge-intervals/) · Medium · 30 minutes · Merge by increasing start

Return disjoint closed intervals covering exactly the same points as the input intervals.

**Constraints** · 1–10000 intervals with 0 ≤ start ≤ end ≤ 10000.

**Example** · [[4,7],[1,4],[9,9]] → [[1,7],[9,9]]

<details><summary>Hint 1</summary>

Sort by the left endpoint. Which output interval can the next item extend?

</details>

<details><summary>Hint 2</summary>

If the next interval starts within the current one, keep the larger end.

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
