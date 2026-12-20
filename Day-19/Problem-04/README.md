# #990 Satisfiability of Equality Equations

[Medium · LeetCode](https://leetcode.com/problems/satisfiability-of-equality-equations/) · Merge equality classes · 30 minutes

Decide whether integers can be assigned to letters so that every equality and inequality holds.

**Constraints**  1–500 expressions of four characters each: two lowercase letters and either == or !=.

**Example**  `["a!=c","a==b","b==c"] → false`

<details><summary>Hint 1</summary>

Can a later equality invalidate an earlier inequality?

</details>

<details><summary>Hint 2</summary>

Equalities are transitive. Inequalities are not.

</details>

<details><summary>Hint 3</summary>

Merge all equalities before inspecting inequalities.

</details>

After your attempt · [Explanation](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
