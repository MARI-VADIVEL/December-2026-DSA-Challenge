# #1319 Number of Operations to Make Network Connected

[Medium · LeetCode](https://leetcode.com/problems/number-of-operations-to-make-network-connected/) · Count network components · 30 minutes

A move relocates an existing cable. Find the minimum moves to connect all computers, or return −1.

**Constraints**  Up to 100,000 computers numbered from zero and 100,000 distinct undirected cables. No self-connections.

**Example**  `n=4, cables=[[0,1],[0,2],[1,2]] → 1`

<details><summary>Hint 1</summary>

How many cables does every spanning tree need?

</details>

<details><summary>Hint 2</summary>

Count components by tracking successful merges.

</details>

<details><summary>Hint 3</summary>

Each spare cable can reduce the component count by one.

</details>

After your attempt · [Explanation](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
