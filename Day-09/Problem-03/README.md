# 150. Evaluate Reverse Polish Notation

Medium · Postfix expression evaluation · 30 minutes · [LeetCode](https://leetcode.com/problems/evaluate-reverse-polish-notation/)

Evaluate a valid postfix expression. A binary operator consumes the two most recent results. Integer division truncates toward zero.

**Constraints** — 1–10,000 tokens. Literals range from −200 to 200. Operators are +, −, * and /. Intermediate results fit a signed 32-bit integer and divisors are nonzero.

**Example** — ["8","3","-","2","*"] → 10

## Progressive hints

<details><summary>Hint 1</summary>

How many results does a number produce?

</details>

<details><summary>Hint 2</summary>

Which popped value is the right operand?

</details>

<details><summary>Hint 3</summary>

Push each computed result so it can become an operand later.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Explanation](Explanation.md) · [Edge cases](TestCases.md)
