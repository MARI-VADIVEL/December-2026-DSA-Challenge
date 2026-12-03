# 2441. Largest Positive Integer That Exists With Its Negative

[Open on LeetCode](https://leetcode.com/problems/largest-positive-integer-that-exists-with-its-negative/) · Easy · 15 minutes

**Pattern** · Opposite-value lookup

Find the largest positive magnitude whose positive and negative forms both occur. Return -1 if none qualifies.

**Input limits** · 1–1000 entries; nonzero values range from -1000 to 1000.

**Example** · `[-8, 3, 8, -3] → 8`

<details><summary>Hint 1</summary>

How would you check for a partner in constant time?

</details>

<details><summary>Hint 2</summary>

When you see x, check for -x among earlier values.

</details>

After your attempt: [Explanation](Explanation.md) · [Java reference](Solution.java) · [Tests](TestCases.md)

## Interview follow-up

If the input is sorted and cannot be modified, can you remove the hash set?

<details><summary>Check your reasoning</summary>

Use left and right indices. A negative sum needs a larger left value; a positive sum needs a smaller right value. The first zero sum has the largest feasible magnitude because the array bounds move inward.

</details>

## Offline practice

Compile `Main.java` and your `Solution.java` in this folder. Run `java Main` and enter `4 -8 3 8 -3`. One valid output is `8`. [Starter and input format](Main.java)

## Debugging drill

A scan returns as soon as it finds an opposite. Find a four-number input that breaks it.

<details><summary>Reveal the diagnosis and fix</summary>

[2,-2,9,-9] exposes the early return. The first match is 2, while 9 qualifies later. Keep the largest verified magnitude until the scan ends.

[Compare approaches](Baseline.java) · [Executable cross-check](CrossCheck.java)

</details>

## Submission record

[Learner-provided HashSet attempt](Attempt-01/Solution.java) shared in chat. [LeetCode accepted submission](https://leetcode.com/submissions/detail/2208629582/). The [AI-assisted reference](Solution.java) is stored separately.
