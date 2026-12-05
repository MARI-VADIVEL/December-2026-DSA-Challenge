# 1052. Grumpy Bookstore Owner

[Open on LeetCode](https://leetcode.com/problems/grumpy-bookstore-owner/) · Medium · 30 minutes · Separate baseline from window gain

Customers arriving in a calm minute are satisfied. Choose one interval of the given duration during which the owner stays calm. Maximize the total satisfied customers.

**Constraints** · The two arrays have equal length n ≤ 20000. 1 ≤ minutes ≤ n. Counts range from 0 to 1000 and grumpy entries are 0 or 1.

**Example** · customers = [4,2,5,1], grumpy = [1,0,1,1], minutes = 2 → 8

<details><summary>Hint 1</summary>

Which customers are satisfied regardless of the chosen interval?

</details>

<details><summary>Hint 2</summary>

Track only the additional customers rescued by each window.

</details>

After your attempt: [Algorithm and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
