# 2150. Find All Lonely Numbers in the Array

[Open on LeetCode](https://leetcode.com/problems/find-all-lonely-numbers-in-the-array/) · Medium · 30 minutes

**Pattern** · Frequency and neighbor lookups

Return values that occur once and have neither adjacent integer present. Any result order is valid.

**Input limits** · 1–100000 entries; values range from 0 to 1000000.

**Example** · `[4, 7, 7, 9, 10, 0] → [4, 0]`

<details><summary>Hint 1</summary>

What disqualifies a value besides duplicates?

</details>

<details><summary>Hint 2</summary>

Check the frequency of x and presence of both neighbors.

</details>

After your attempt: [Explanation](Explanation.md) · [Java reference](Solution.java) · [Tests](TestCases.md)

## Interview follow-up

Which input makes a presence-only set incorrectly report a lonely value?

<details><summary>Check your reasoning</summary>

[4,4,9]. A set contains 4 and neither neighbor; it misses the second 4. Counts eliminate both copies, leaving 9.

</details>

## Offline practice

Compile `Main.java` and your `Solution.java` in this folder. Run `java Main` and enter `6 4 7 7 9 10 0`. One valid output is `[4, 0]`. [Starter and input format](Main.java)

## Debugging drill

A sorted scan accepts a value if either neighboring gap exceeds one. Test [1,2,8].

<details><summary>Reveal the diagnosis and fix</summary>

Only 8 is lonely. For 2 the right gap is 6, but the left gap is 1. Check both sides and treat a missing endpoint as clear.

[Compare approaches](Baseline.java) · [Executable cross-check](CrossCheck.java)

</details>
