# #1579 Remove Max Number of Edges to Keep Graph Fully Traversable

[Hard · LeetCode](https://leetcode.com/problems/remove-max-number-of-edges-to-keep-graph-fully-traversable/) · Share a spanning forest · 45 minutes

Alice can use edges of type 1 or 3, Bob can use 2 or 3. Maximize the number removed while both can reach every vertex, or return −1.

**Constraints**  Up to 100,000 vertices and 100,000 distinct typed undirected edges. Labels start at 1. The same pair can have different types.

**Example**  `n=3, edges=[[1,1,2],[2,1,2],[3,1,2],[3,2,3]] → 2`

<details><summary>Hint 1</summary>

Which type can move both users closer to connectivity at once?

</details>

<details><summary>Hint 2</summary>

Build a maximal forest using shared edges first.

</details>

<details><summary>Hint 3</summary>

Then connect the remaining components separately for each traveler.

</details>

After your attempt · [Explanation](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
