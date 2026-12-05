# 2269. Find the K-Beauty of a Number

[Open on LeetCode](https://leetcode.com/problems/find-the-k-beauty-of-a-number/) · Easy · 15 minutes · Slide a decimal digit window

Count the k-digit substrings of num whose nonzero numeric value divides num evenly. Count each occurrence, including a window with leading zeros if its value qualifies.

**Constraints** · 1 ≤ num ≤ 10⁹. k is between 1 and the number of digits.

**Example** · num = 12012, k = 2 → 3

<details><summary>Hint 1</summary>

List overlapping digit windows, keeping repeats.

</details>

<details><summary>Hint 2</summary>

Modulo 10 to the power k exposes the last k digits. Drop one digit to move left.

</details>

After your attempt: [Algorithm and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
