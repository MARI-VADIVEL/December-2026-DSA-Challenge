# 649. Dota2 Senate

Medium · Two queues of future turns · 30 minutes · [LeetCode](https://leetcode.com/problems/dota2-senate/)

Senators act in cyclic order. Each active senator can permanently ban an opponent. Assuming optimal play for both parties, return Radiant or Dire according to who can secure victory.

**Constraints** — 1–10,000 seats. R and D identify the two parties.

**Example** — DRR → Radiant

## Progressive hints

<details><summary>Hint 1</summary>

Which opponent is most urgent to stop?

</details>

<details><summary>Hint 2</summary>

Store each party’s upcoming turns in increasing order.

</details>

<details><summary>Hint 3</summary>

The earlier front acts and returns one round later. The other front is removed.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Walkthrough](Explanation.md) · [Edge cases](TestCases.md)
