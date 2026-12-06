# 974. Subarray Sums Divisible by K

[Practice on LeetCode](https://leetcode.com/problems/subarray-sums-divisible-by-k/) · Medium · 30 minutes

**Pattern** · Count equal prefix remainders

Count nonempty contiguous ranges whose sum is divisible by k. Negative numbers and zero are allowed.

**Input limits** · 1–30000 elements between −10000 and 10000. 2 ≤ k ≤ 10000.

**Example** · nums=[-1,2,1], k=3 → 1

<details><summary>Hint 1</summary>

Express a range sum as the difference of two prefix sums.

</details>

<details><summary>Hint 2</summary>

Which two prefix remainders give a difference divisible by k?

</details>

After your attempt: [Algorithm and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge cases](TestCases.md)
