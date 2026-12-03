# 1410. HTML Entity Parser

[LeetCode](https://leetcode.com/problems/html-entity-parser/) · Medium · 30 minutes · Left-to-right token parsing

Decode six HTML entities in the original text in one pass. Keep every other character literally.

**Constraints** · 1–100000 characters. Supported tokens: &amp;amp; &amp;quot; &amp;apos; &amp;lt; &amp;gt; &amp;frasl; (ampersand, double quote, apostrophe, less-than, greater-than and slash).

**Example** · `"&amp;lt;"` → `"&lt;"`

<details><summary>Hint 1</summary>

Try recognizing a token only at an ampersand.

</details>

<details><summary>Hint 2</summary>

After a match, advance by its entire length. Never rescan emitted text.

</details>

After your attempt: [Explanation](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)

## Console exercise

Compile with `javac Main.java Solution.java`. Run `java Main` and enter these lines:

```text
A &amp; B
```

Expected output: `A & B`.

## Interview drill

What does `&amp;gt;` become after exactly one decoding pass?

<details><summary>Compare your reasoning</summary>

The four-character result is `&gt;`. The new ampersand is output and never visited as input.

</details>
