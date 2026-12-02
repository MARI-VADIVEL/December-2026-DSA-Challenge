# 3160. Find the Number of Distinct Colors Among the Balls

[Open on LeetCode](https://leetcode.com/problems/find-the-number-of-distinct-colors-among-the-balls/) · Medium · 30 minutes

**Pattern** · Two coordinated hash maps

After each ball is painted, report how many different colors are currently in use. Repainting replaces the previous color.

**Input limits** · Up to 100000 queries; ball labels range from 0 to limit, with limit up to 10⁹. Colors are positive.

**Example** · `4, [[1, 7], [2, 7], [1, 8], [2, 8]] → [1, 1, 2, 1]`

<details><summary>Hint 1</summary>

Which old color might disappear?

</details>

<details><summary>Hint 2</summary>

Track the color on each painted ball and the ball count per active color.

</details>

After your attempt: [Explanation](Explanation.md) · [Java reference](Solution.java) · [Tests](TestCases.md)

## Interview follow-up

How would you support a query that removes paint?

<details><summary>Check your reasoning</summary>

Remove the ball mapping if present, decrement the old color count and erase a zero count. Leave an unpainted ball unchanged. The number of active colors is still the count-map size.

</details>

## Offline practice

Compile `Main.java` and your `Solution.java` in this folder. Run `java Main` and enter `4 4 1 7 2 7 1 8 2 8`. One valid output is `[1, 1, 2, 1]`. [Starter and input format](Main.java)

## Debugging drill

A repaint immediately removes the previous color from a global set. Trace [[0,4],[1,4],[0,7]].

<details><summary>Reveal the diagnosis and fix</summary>

Ball 1 still has color 4. The correct counts are [1,1,2]. Keep a usage count per color and remove it only when the last ball leaves.

[Compare approaches](Baseline.java) · [Executable cross-check](CrossCheck.java)

</details>
