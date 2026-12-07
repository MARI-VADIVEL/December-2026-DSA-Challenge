# 719. Find K-th Smallest Pair Distance

[Open on LeetCode](https://leetcode.com/problems/find-k-th-smallest-pair-distance/) · Hard · 45 minutes · Find a distance by counting pairs

Form the absolute differences of all pairs of distinct indices. Return the kth smallest difference, counting duplicates.

**Input limits** · 2–10000 values, each from 0 to 1000000. k is between 1 and n(n−1)/2.

**Example** · nums=[1,1,4,7], k=4 → 3

<details><summary>Hint 1</summary>

Instead of listing distances, count how many are at most a candidate distance.

</details>

<details><summary>Hint 2</summary>

Sort first. For each right endpoint, slide left past partners that are too far away.

</details>

After your attempt: [Explanation and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
