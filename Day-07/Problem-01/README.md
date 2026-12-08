# 1122. Relative Sort Array

[Practice on LeetCode](https://leetcode.com/problems/relative-sort-array/) · Easy · 15 minutes · Counting sort with a custom order

Order the values in arr1 by their positions in arr2. Put values absent from arr2 at the end in increasing order, preserving every copy.

**Constraints** · Both lengths are 1–1000. Values are 0–1000. Each arr2 value is distinct and occurs in arr1.

**Example** · [4,2,4,1,3], order [4,3] → [4,4,3,1,2]

<details><summary>Hint 1</summary>

How many different values can you see?

</details>

<details><summary>Hint 2</summary>

Write the requested values from their frequency buckets, then visit the other buckets in numeric order.

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
