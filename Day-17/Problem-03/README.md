# #547 Number of Provinces

[Medium · LeetCode](https://leetcode.com/problems/number-of-provinces/) · Connected components · 30 minutes

Count the groups of cities connected directly or through other cities.

**Constraints**  The input is a symmetric square binary adjacency matrix for 1–200 cities with ones on the diagonal.

**Example**  `[[1,1,0],[1,1,0],[0,0,1]] → 2`

<details><summary>Hint 1</summary>

A city belongs to exactly one component.

</details>

<details><summary>Hint 2</summary>

Start a search from each unseen city.

</details>

<details><summary>Hint 3</summary>

Scan the current city’s entire matrix row to find neighbors.

</details>

**After your attempt** · [Walkthrough](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Tests](TestCases.md)
