# #802 Find Eventual Safe States

[Medium · LeetCode](https://leetcode.com/problems/find-eventual-safe-states/) · Eliminate terminal vertices · 30 minutes

Return the vertices from which every possible directed walk eventually stops, in increasing order.

**Constraints**  1–10,000 vertices, 1–40,000 edges. Neighbor lists are sorted and may include the vertex itself.

**Example**  `[[1,2],[1],[]] → [2]`

<details><summary>Hint 1</summary>

Could a vertex with one safe exit and one cyclic exit be safe?

</details>

<details><summary>Hint 2</summary>

Terminal vertices are safe immediately.

</details>

<details><summary>Hint 3</summary>

Track unresolved outgoing edges and notify predecessors when an exit becomes safe.

</details>

After your attempt · [Walkthrough](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Edge cases](TestCases.md)
