# #1845 Seat Reservation Manager

[Medium · LeetCode](https://leetcode.com/problems/seat-reservation-manager/) · Recycle the smallest available seat · 30 minutes

Manage seats 1 through n. reserve() returns and reserves the smallest available seat. unreserve(s) releases a reserved seat.

**Example**　For n = 3, reserve twice, release seat 1, then reserve twice. The returned seat numbers are 1,2,1,3.

**Constraints**　1–100,000 seats and up to 100,000 operations. Calls are valid and a reserve always has a seat available.

## Progressive hints

<details><summary>Hint 1</summary>

Unused seats begin as one increasing sequence.

</details>

<details><summary>Hint 2</summary>

Which released seats could be smaller than the next unused seat?

</details>

<details><summary>Hint 3</summary>

Use a counter for new seats and a min-heap for returned ones.

</details>

## After your attempt

[Dry run and explanation](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
