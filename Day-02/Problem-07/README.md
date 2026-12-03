# 2147. Number of Ways to Divide a Long Corridor

[LeetCode](https://leetcode.com/problems/number-of-ways-to-divide-a-long-corridor/) · Hard · 45 minutes · Count choices between seat pairs

Split a corridor into sections, each containing exactly two seats. Count the possible divider layouts modulo 1000000007.

**Constraints** · 1–100000 characters. S denotes a seat and P a plant. Dividers go between neighboring positions.

**Example** · `"SSPPSS"` → `3`

<details><summary>Hint 1</summary>

Count seats first: which totals are impossible?

</details>

<details><summary>Hint 2</summary>

Between the second seat of one section and the first of the next, how many cuts can you make?

</details>

After your attempt: [Explanation](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)

## Console exercise

Compile with `javac Main.java Solution.java`. Run `java Main` and enter these lines:

```text
SSPPSS
```

Expected output: `3`.

## Interview drill

If two seat pairs have three plants between them, how many choices does that gap contribute?

<details><summary>Compare your reasoning</summary>

Four. A divider can go immediately after the second seat, between successive plants, or immediately before the third seat. Trailing plants after the last seat pair contribute no factor.

</details>
