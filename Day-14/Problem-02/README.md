# #129 Sum Root to Leaf Numbers

[Medium · LeetCode](https://leetcode.com/problems/sum-root-to-leaf-numbers/) · Carry a decimal prefix · 30 minutes

Read each root-to-leaf digit sequence as a decimal number and return the sum of all those numbers.

**Example (level-order input)**　[4,9,0,5,1] → 495 + 491 + 40 = 1026.

**Constraints**　1–1,000 nodes, digits 0–9, depth at most 10. The answer fits a signed 32-bit integer.

## Progressive hints

<details><summary>Hint 1</summary>

What happens to 49 when the next digit is 5?

</details>

<details><summary>Hint 2</summary>

Carry the prefix as an argument, so siblings each receive their own copy.

</details>

<details><summary>Hint 3</summary>

Add a number only when both children are absent.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Edge cases](TestCases.md)
