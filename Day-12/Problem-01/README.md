# #1863 Sum of All Subset XOR Totals

[Easy · LeetCode](https://leetcode.com/problems/sum-of-all-subset-xor-totals/) · Include or skip each value · 15 minutes

Sum the XOR of every subset of array positions. The empty subset contributes zero.

**Example**　[2, 3] → 6

**Constraints**　1–12 values, each from 1 to 20.

## Hints

<details><summary>Hint 1</summary>

Carry the running XOR down a decision tree.

</details>

<details><summary>Hint 2</summary>

For a faster sum, count the subsets that contribute to one bit.

</details>

<details><summary>Hint 3</summary>

Toggle a fixed index containing that bit to pair subsets with opposite parity.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
