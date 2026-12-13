# #50 Pow(x, n)

[Medium · LeetCode](https://leetcode.com/problems/powx-n/) · Exponentiation by squaring · 30 minutes

Compute x raised to integer exponent n, including negative exponents.

**Example**　x = 2, n = −3 → 0.125

**Constraints**　−100 < x < 100. Signed 32-bit exponent. Zero base requires a positive exponent. The result lies within ±10⁴.

## Hints

<details><summary>Hint 1</summary>

What is the identity when n reaches zero?

</details>

<details><summary>Hint 2</summary>

Compute the half power once and reuse it.

</details>

<details><summary>Hint 3</summary>

Normalize a negative exponent after converting it to long.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
