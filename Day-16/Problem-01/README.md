# #703 Kth Largest Element in a Stream

[Easy · LeetCode](https://leetcode.com/problems/kth-largest-element-in-a-stream/) · Bounded min-heap · 15 minutes

Design KthLargest(k, nums). Each add(value) inserts one occurrence and returns the kth largest value seen so far, counting duplicates.

**Example**　k = 2, nums = [4,1]. Calls add(7), add(3), add(4) return [4,4,4].

**Constraints**　0–10,000 initial values. 1 ≤ k ≤ nums.length + 1. Values lie within ±10,000. Up to 10,000 additions.

## Progressive hints

<details><summary>Hint 1</summary>

Which k values can affect the answer?

</details>

<details><summary>Hint 2</summary>

When those k are stored, which one sets the cutoff?

</details>

<details><summary>Hint 3</summary>

Keep a min-heap. A larger new value can replace its root.

</details>

## After your attempt

[Dry run and explanation](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
