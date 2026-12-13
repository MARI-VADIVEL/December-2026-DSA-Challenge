# #390 Elimination Game

[Medium · LeetCode](https://leetcode.com/problems/elimination-game/) · Reflect a recursive subproblem · 30 minutes

Start with 1 through n. Delete the first remaining value and then every other value left to right. Reverse direction after each pass. Return the last value.

**Example**　n = 9 → 6

**Constraints**　1 ≤ n ≤ 10⁹.

## Hints

<details><summary>Hint 1</summary>

List survivors after the first pass.

</details>

<details><summary>Hint 2</summary>

Scale the even survivors by two.

</details>

<details><summary>Hint 3</summary>

Mirror the next right-to-left pass into a left-to-right problem.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
