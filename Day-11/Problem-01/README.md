# 933. Number of Recent Calls

Easy · FIFO timestamp expiry · 15 minutes · [LeetCode](https://leetcode.com/problems/number-of-recent-calls/)

Implement RecentCounter.ping(t). Add the new call at time t and return the number of calls from t−3000 through t, including both endpoints.

**Constraints** — 1 ≤ t ≤ 10⁹. Times strictly increase. At most 10,000 calls.

**Example** — ping at [10, 3010, 3011] → [1, 2, 2]

## Progressive hints

<details><summary>Hint 1</summary>

Which timestamp expires first?

</details>

<details><summary>Hint 2</summary>

Once a call expires, can it ever qualify again?

</details>

<details><summary>Hint 3</summary>

Append at the back and remove front timestamps strictly below t−3000.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Walkthrough](Explanation.md) · [Edge cases](TestCases.md)
