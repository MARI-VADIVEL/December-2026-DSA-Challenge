# 1646. Get Maximum in Generated Array

[LeetCode](https://leetcode.com/problems/get-maximum-in-generated-array/) · Easy

Generate a[0]=0, a[1]=1, a[2i]=a[i], a[2i+1]=a[i]+a[i+1] through index n; return maximum. 0<=n<=100.

<details><summary>Hint 1</summary>Define a state for a prefix or suffix and its base case.</details>

<details><summary>Hint 2</summary>Earlier indices determine each entry; scan in increasing order. For n=7 the array is 0,1,1,2,1,3,2,3. O(n) time and space.</details>

AI-assisted reference: [Solution](Solution.java) · [Explanation](Explanation.md) · [Edge tests](EdgeTest.java).

Acceptance: learner confirmed December 23.
