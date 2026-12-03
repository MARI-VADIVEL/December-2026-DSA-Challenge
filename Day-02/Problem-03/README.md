# 1347. Minimum Number of Steps to Make Two Strings Anagram

[LeetCode](https://leetcode.com/problems/minimum-number-of-steps-to-make-two-strings-anagram/) · Medium · 30 minutes · Frequency deficits

Replace letters in t until its counts match s. Find the fewest single-letter replacements.

**Constraints** · Equal lengths from 1 to 50000; lowercase English letters.

**Example** · `"aabb", "abcc"` → `2`

<details><summary>Hint 1</summary>

Count how many copies of each letter t lacks.

</details>

<details><summary>Hint 2</summary>

Can one replacement supply more than one missing copy?

</details>

After your attempt: [Explanation](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)

## Console exercise

Compile with `javac Main.java Solution.java`. Run `java Main` and enter these lines:

```text
aabb
abcc
```

Expected output: `2`.

## Interview drill

A candidate returns the sum of absolute frequency differences. Trace `ab` and `aa`.

<details><summary>Compare your reasoning</summary>

The difference is −1 for a and +1 for b. Changing a single a into b fixes both. The absolute sum is 2 but only one replacement is required.

</details>
