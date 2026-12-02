# 2341. Maximum Number of Pairs in Array

[Open on LeetCode](https://leetcode.com/problems/maximum-number-of-pairs-in-array/) · Easy · 15 minutes

**Pattern** · Unmatched values

Count disjoint equal-value pairs, then return [pairs, unused elements].

**Input limits** · 1–100 entries; each value is between 0 and 100 inclusive.

**Example** · `[4, 4, 4, 2, 2] → [2, 1]`

<details><summary>Hint 1</summary>

What happens on the second occurrence?

</details>

<details><summary>Hint 2</summary>

Track whether each value has one unmatched copy.

</details>

After your attempt: [Explanation](Explanation.md) · [Java reference](Solution.java) · [Tests](TestCases.md)

## Interview follow-up

Can a streaming implementation return the answer without storing the entire array?

<details><summary>Check your reasoning</summary>

Yes. Track a parity flag per value and a count of completed pairs. Each new value changes just one flag. Stream length minus twice the completed pairs gives the leftovers.

</details>

## Offline practice

Compile `Main.java` and your `Solution.java` in this folder. Run `java Main` and enter `5 4 4 4 2 2`. One valid output is `[2, 1]`. [Starter and input format](Main.java)

## Debugging drill

A scan counts a pair whenever adjacent sorted values match, then always advances one position. Trace [3,3,3].

<details><summary>Reveal the diagnosis and fix</summary>

It counts indices (0,1) and (1,2). Index 1 was consumed twice. After matching, advance past both members. The expected result is [1,1].

[Compare approaches](Baseline.java) · [Executable cross-check](CrossCheck.java)

</details>
