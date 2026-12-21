# #743 Network Delay Time

[Medium · LeetCode](https://leetcode.com/problems/network-delay-time/) · Dijkstra on directed edges · 30 minutes

A signal starts at node k. Find the earliest time all nodes can receive it, or −1 if any node is unreachable.

**Constraints**  1–100 nodes numbered from one. Up to 6,000 distinct directed edges, each with delay 0–100.

**Example**  `n=3, k=1, times=[[1,2,8],[1,3,2],[3,2,3]] → 5`

<details><summary>Hint 1</summary>

An earlier discovery can have a larger delay.

</details>

<details><summary>Hint 2</summary>

Process the smallest tentative arrival next.

</details>

<details><summary>Hint 3</summary>

Relax outgoing edges and ignore heap entries whose arrival has been improved.

</details>

After your attempt · [Explanation](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
