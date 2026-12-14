# #52 N-Queens II

[Hard · LeetCode](https://leetcode.com/problems/n-queens-ii/) · Prune attacked columns with masks · 45 minutes

Count placements of n queens on an n by n board with no shared row, column or diagonal.

**Example**　n = 4 → 2. Using zero-based columns, the placements are [1,3,0,2] and [2,0,3,1].

**Constraints**　1 ≤ n ≤ 9.

## Hints

<details><summary>Hint 1</summary>

Place exactly one queen in each row.

</details>

<details><summary>Hint 2</summary>

Track occupied columns and the attacks arriving from both diagonals.

</details>

<details><summary>Hint 3</summary>

For the next row shift the two diagonal masks in opposite directions.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
