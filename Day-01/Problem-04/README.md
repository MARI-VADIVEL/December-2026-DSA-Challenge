# 1282. Group the People Given the Group Size They Belong To

[Open on LeetCode](https://leetcode.com/problems/group-the-people-given-the-group-size-they-belong-to/) · Medium · 30 minutes

**Pattern** · Hash buckets by required size

Group person IDs so every person belongs to a group of their requested size. Return any valid partition.

**Input limits** · 1–500 people; each requested size is between 1 and n. A valid partition exists.

**Example** · `[2, 1, 2, 2, 2] → [[1], [0, 2], [3, 4]]`

<details><summary>Hint 1</summary>

Which people may share a group?

</details>

<details><summary>Hint 2</summary>

Keep one unfinished group for each requested size.

</details>

After your attempt: [Explanation](Explanation.md) · [Java reference](Solution.java) · [Tests](TestCases.md)

## Interview follow-up

What changes if the input may be invalid?

<details><summary>Check your reasoning</summary>

Reject a size outside 1..n before grouping. After processing, a nonempty pending bucket proves that its size class could not be partitioned.

</details>
