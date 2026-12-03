# 1941. Check if All Characters Have Equal Number of Occurrences

[LeetCode](https://leetcode.com/problems/check-if-all-characters-have-equal-number-of-occurrences/) · Easy · 15 minutes · Character frequencies

Decide whether every letter that occurs in a word occurs equally often.

**Constraints** · 1–1000 lowercase English letters.

**Example** · `"aabbcc"` → `true`

<details><summary>Hint 1</summary>

How many counters are enough?

</details>

<details><summary>Hint 2</summary>

Compare positive counts with the count of the first letter.

</details>

After your attempt: [Explanation](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)

## Console exercise

Compile with `javac Main.java Solution.java`. Run `java Main` and enter these lines:

```text
aab
```

Expected output: `false`.

## Interview drill

Why does removing the positive-count check break the input `zz`?

<details><summary>Compare your reasoning</summary>

Only slot 25 holds 2. Slot 0 holds 0 because a is absent. Comparing slot 0 with 2 incorrectly rejects the word.

</details>
