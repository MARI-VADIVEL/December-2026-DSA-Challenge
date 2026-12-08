# 2446. Determine if Two Events Have Conflict

[Practice on LeetCode](https://leetcode.com/problems/determine-if-two-events-have-conflict/) · Easy · 15 minutes · Closed-interval overlap

Two events each have a start and end time on the same day. Decide whether they share at least one instant.

**Constraints** · Each input has two valid zero-padded HH:MM times, with start ≤ end.

**Example** · ["09:15","10:00"], ["10:00","10:20"] → true

<details><summary>Hint 1</summary>

Find the later start and the earlier end.

</details>

<details><summary>Hint 2</summary>

A shared endpoint counts. Fixed-width times compare in chronological order as strings.

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
