# 1310. XOR Queries of a Subarray

[Practice on LeetCode](https://leetcode.com/problems/xor-queries-of-a-subarray/) · Medium · 30 minutes

**Pattern** · Prefix XOR for range queries

For each zero-based inclusive range [l,r], return the XOR of its elements in query order.

**Input limits** · Array and query counts are 1–30000. Values are 1–10⁹. Each query satisfies 0 ≤ l ≤ r < n.

**Example** · arr=[2,7,3], queries=[[1,2],[0,0]] → [4,2]

<details><summary>Hint 1</summary>

What happens when a number is XORed with itself?

</details>

<details><summary>Hint 2</summary>

Store the XOR of the first i values, including a zero entry for i=0.

</details>

After your attempt: [Algorithm and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
