# 2283. Check if Number Has Equal Digit Count and Digit Value

[LeetCode](https://leetcode.com/problems/check-if-number-has-equal-digit-count-and-digit-value/) · Easy · 15 minutes · Digit-to-index counts

At each position i, the digit written there should equal the number of times digit i occurs in the entire string.

**Constraints** · 1–10 characters, each a decimal digit.

**Example** · `"1210"` → `true`

<details><summary>Hint 1</summary>

What does position 0 claim about zeros?

</details>

<details><summary>Hint 2</summary>

Convert a digit character to an integer with ch - &#x27;0&#x27;.

</details>

After your attempt: [Explanation](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)

## Console exercise

Compile with `javac Main.java Solution.java`. Run `java Main` and enter these lines:

```text
1210
```

Expected output: `true`.

## Interview drill

For `030`, which position disproves the claim immediately?

<details><summary>Compare your reasoning</summary>

Index 0 claims zero copies of digit 0. The string actually contains two. Skipping a written zero would discard evidence.

</details>
