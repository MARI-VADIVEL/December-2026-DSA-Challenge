# #1184 Distance Between Bus Stops

[Easy · LeetCode](https://leetcode.com/problems/distance-between-bus-stops/) · Two arcs of a cycle · 15 minutes

A bus can travel either way around a circular route. Return the shorter distance between the two stops.

**Constraints**  1–10,000 stops numbered from zero. Each nonnegative segment length is at most 10,000; segment i leads to (i+1) modulo n.

**Example**  `distance=[4,1,6,2], start=3, destination=1 → 6`

<details><summary>Hint 1</summary>

How many simple routes join two stops on a cycle?

</details>

<details><summary>Hint 2</summary>

Compute the total length once.

</details>

<details><summary>Hint 3</summary>

Between the smaller and larger index, include the first segment and exclude the last.

</details>

After your attempt · [Explanation](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
