# 2364. Count Number of Bad Pairs

[Open on LeetCode](https://leetcode.com/problems/count-number-of-bad-pairs/) · Medium · 30 minutes

**Pattern** · Count pairs by an invariant

Count index pairs i < j for which the difference in values differs from the distance between indices.

**Input limits** · 1–100000 entries; values range from 1 to 1000000000.

**Example** · `[2, 3, 2, 5] → 3`

<details><summary>Hint 1</summary>

Rearrange the equality for a good pair.

</details>

<details><summary>Hint 2</summary>

How many earlier keys differ from the current key?

</details>

After your attempt: [Explanation](Explanation.md) · [Java reference](Solution.java) · [Tests](TestCases.md)

## Interview follow-up

Can independently processed chunks be combined?

<details><summary>Check your reasoning</summary>

Use global indices for the keys in both chunks. Cross-chunk good pairs are the sum of leftCount[key] times rightCount[key]. Subtract this from leftLength times rightLength and add the two internal bad counts. Use long products.

</details>

## Offline practice

Compile `Main.java` and your `Solution.java` in this folder. Run `java Main` and enter `4 2 3 2 5`. One valid output is `3`. [Starter and input format](Main.java)

## Debugging drill

A solution updates the current key count before reading how many earlier keys match. Trace [1].

<details><summary>Reveal the diagnosis and fix</summary>

There are zero earlier indices. Updating first gives one matching index, which makes the bad-pair increment negative. Read the prior frequency before insertion.

[Compare approaches](Baseline.java) · [Executable cross-check](CrossCheck.java)

</details>
