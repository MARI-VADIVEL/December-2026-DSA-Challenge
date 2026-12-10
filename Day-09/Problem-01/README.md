# 1544. Make The String Great

Easy · Adjacent-pair cancellation · 15 minutes · [LeetCode](https://leetcode.com/problems/make-the-string-great/)

Erase adjacent copies of the same letter in opposite cases until no such pair remains. Return the surviving letters in order.

**Constraints** — The input contains 1–100 English letters.

**Example** — abBAx → x

## Progressive hints

<details><summary>Hint 1</summary>

What can change when the next letter arrives?

</details>

<details><summary>Hint 2</summary>

Only the last surviving letter touches it.

</details>

<details><summary>Hint 3</summary>

Use a mutable string as a stack and remove its last character on a match.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Explanation](Explanation.md) · [Edge cases](TestCases.md)
