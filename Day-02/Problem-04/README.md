# 1400. Construct K Palindrome Strings

[LeetCode](https://leetcode.com/problems/construct-k-palindrome-strings/) · Medium · 30 minutes · Odd counts and palindrome centers

Arrange all letters into exactly k nonempty palindromes. Decide whether it is possible.

**Constraints** · 1–100000 lowercase letters; 1 ≤ k ≤ 100000.

**Example** · `"aabbc", 3` → `true`

<details><summary>Hint 1</summary>

How many odd-frequency letters fit in one palindrome?

</details>

<details><summary>Hint 2</summary>

Also check that k nonempty strings can be formed.

</details>

After your attempt: [Explanation](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)

## Console exercise

Compile with `javac Main.java Solution.java`. Run `java Main` and enter these lines:

```text
aabbc
3
```

Expected output: `true`.

## Interview drill

For `aabb`, why can k be 3 even though no frequency is odd?

<details><summary>Compare your reasoning</summary>

Use aa, b, b. The number of odd frequencies gives a lower bound on required centers. You can split pairs to make additional groups.

</details>
