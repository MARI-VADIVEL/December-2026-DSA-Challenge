# 1283. Find the Smallest Divisor Given a Threshold

[Open on LeetCode](https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/) · Medium · 30 minutes · Find the first feasible divisor

Divide each array entry by the same positive integer and round each quotient up. Return the smallest divisor for which the sum fits the threshold.

**Input limits** · 1–50000 entries, each from 1 to 1000000. The threshold is between the array length and 1000000.

**Example** · nums=[2,5,9], threshold=6 → 3

<details><summary>Hint 1</summary>

How does increasing the divisor affect the rounded sum?

</details>

<details><summary>Hint 2</summary>

A divisor equal to the maximum value always works. Search for the first working divisor.

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
