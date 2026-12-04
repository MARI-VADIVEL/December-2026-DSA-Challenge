# 2337. Move Pieces to Obtain a String

[LeetCode](https://leetcode.com/problems/move-pieces-to-obtain-a-string/) · Medium · 30 minutes · Align pieces while skipping blanks

On a line, L can slide left into an adjacent blank and R can slide right. Decide whether start can become target.

**Constraints** · Equal lengths from 1 to 100000; symbols are L, R and underscore (blank).

**Example** · "_L_R", "L__R" → true

<details><summary>Hint 1</summary>

Can two pieces ever pass each other?

</details>

<details><summary>Hint 2</summary>

Match corresponding pieces and compare their original and target indices.

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
