# #295 Find Median from Data Stream

[Hard · LeetCode](https://leetcode.com/problems/find-median-from-data-stream/) · Balance two heaps · 45 minutes

Maintain a stream of integers. addNum inserts a value. findMedian returns the middle value of an odd-length stream or the average of the two middle values for even length.

**Example**　Add 5 and 1: median 3.0. Add 9: median 5.0.

**Constraints**　Values lie within ±100,000. Up to 50,000 combined calls. A median query follows at least one insertion.

## Progressive hints

<details><summary>Hint 1</summary>

Only the two middle values are needed for a query.

</details>

<details><summary>Hint 2</summary>

Keep a max-heap for the lower half and a min-heap for the upper half.

</details>

<details><summary>Hint 3</summary>

Keep the lower heap the same size as the upper heap or one larger.

</details>

## After your attempt

[Dry run and explanation](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
