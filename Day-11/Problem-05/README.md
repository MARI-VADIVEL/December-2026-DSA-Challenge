# 239. Sliding Window Maximum

Hard · Fixed window with a decreasing deque · 45 minutes · [LeetCode](https://leetcode.com/problems/sliding-window-maximum/)

Return the maximum of each consecutive window of k elements, in order.

**Constraints** — 1 ≤ k ≤ n ≤ 100,000. Values range from −10,000 to 10,000.

**Example** — [4,1,3,3,2], k=2 → [4,3,3,3]

## Progressive hints

<details><summary>Hint 1</summary>

When does index i stop belonging to the window?

</details>

<details><summary>Hint 2</summary>

Can a smaller, older value beat a larger, newer one?

</details>

<details><summary>Hint 3</summary>

Expire stale indices at the front and discard dominated indices at the back.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Walkthrough](Explanation.md) · [Edge cases](TestCases.md)
