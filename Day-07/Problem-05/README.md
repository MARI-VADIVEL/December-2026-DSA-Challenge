# 435. Non-overlapping Intervals

[Practice on LeetCode](https://leetcode.com/problems/non-overlapping-intervals/) · Medium · 30 minutes · Earliest-finish scheduling

Remove as few intervals as possible so the survivors do not overlap. Here two intervals may touch at an endpoint.

**Constraints** · 1–100000 intervals, with −50000 ≤ start < end ≤ 50000.

**Example** · [[1,5],[1,2],[2,4],[4,6]] → 1

<details><summary>Hint 1</summary>

Minimizing removals is equivalent to keeping as many intervals as possible.

</details>

<details><summary>Hint 2</summary>

Choose the compatible interval that finishes earliest.

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
