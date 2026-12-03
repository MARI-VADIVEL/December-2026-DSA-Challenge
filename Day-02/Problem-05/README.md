# 1750. Minimum Length of String After Deleting Similar Ends

[LeetCode](https://leetcode.com/problems/minimum-length-of-string-after-deleting-similar-ends/) · Medium · 30 minutes · Trim matching end runs

While the ends match, remove a nonempty same-letter prefix and suffix without overlap. Find the minimum remaining length.

**Constraints** · 1–100000 letters from a, b and c.

**Example** · `"aabcca"` → `3`

<details><summary>Hint 1</summary>

Which action removes the most copies at matching ends?

</details>

<details><summary>Hint 2</summary>

Store the matched letter before moving either pointer.

</details>

After your attempt: [Explanation](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)

## Console exercise

Compile with `javac Main.java Solution.java`. Run `java Main` and enter these lines:

```text
aabcca
```

Expected output: `3`.

## Interview drill

Why do the outer and inner loops use different boundary checks on `aaa`?

<details><summary>Compare your reasoning</summary>

Starting a deletion needs two distinct positions. Once a matching pair exists, an entire same-letter run can disappear, including the last index.

</details>
