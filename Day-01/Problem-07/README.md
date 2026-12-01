# 2306. Naming a Company

[Open on LeetCode](https://leetcode.com/problems/naming-a-company/) · Hard · 45 minutes

**Pattern** · Suffix sets and ordered counting

Swap the first letters of two different ideas. Count ordered pairs for which both resulting words are absent from the input.

**Input limits** · 2–50000 distinct lowercase English words, each 1–10 characters long.

**Example** · `["ax", "ay", "by", "bz"] → 2`

<details><summary>Hint 1</summary>

Separate the initial letter from the suffix.

</details>

<details><summary>Hint 2</summary>

For two initials, which suffixes would produce an existing word after a swap?

</details>

<details><summary>Hint 3</summary>

Count exclusive suffixes on both sides and include both orders.

</details>

After your attempt: [Explanation](Explanation.md) · [Java reference](Solution.java) · [Tests](TestCases.md)

## Interview follow-up

How would the answer change for unordered pairs of ideas?

<details><summary>Check your reasoning</summary>

For each pair of initial letters use the product of the two exclusive suffix counts once. The original factor of two counts the two possible orders.

</details>
