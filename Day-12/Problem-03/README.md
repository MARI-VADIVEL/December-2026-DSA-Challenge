# #779 K-th Symbol in Grammar

[Medium · LeetCode](https://leetcode.com/problems/k-th-symbol-in-grammar/) · Parent and child parity · 30 minutes

Start at row 1 with 0. In each new row replace 0 by 01 and 1 by 10. Return position k of row n, counting from one.

**Example**　n = 4, k = 6 → 0

**Constraints**　1 ≤ n ≤ 30 and 1 ≤ k ≤ 2^(n−1).

## Hints

<details><summary>Hint 1</summary>

Which parent owns adjacent child positions?

</details>

<details><summary>Hint 2</summary>

Switch to zero-based positions and inspect the low bit.

</details>

<details><summary>Hint 3</summary>

Each right turn flips the symbol. Count right turns modulo two.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
