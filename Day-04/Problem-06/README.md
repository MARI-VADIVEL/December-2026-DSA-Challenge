# 1358. Number of Substrings Containing All Three Characters

[Open on LeetCode](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/) · Medium · 30 minutes · Count valid starts for each end

Count contiguous substrings that contain at least one a, one b and one c.

**Constraints** · Length is from 3 to 50000. Only a, b and c occur.

**Example** · s = "abca" → 3

<details><summary>Hint 1</summary>

Fix the ending index. How many different starting indices work?

</details>

<details><summary>Hint 2</summary>

Shrink while all three exist. Every start you passed still works for the same right end.

</details>

After your attempt: [Algorithm and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
