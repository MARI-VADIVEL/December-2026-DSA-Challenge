# #1436 Destination City

[Easy · LeetCode](https://leetcode.com/problems/destination-city/) · Find a sink · 15 minutes

Given shuffled legs of one directed trip, return the city where the trip ends.

**Constraints**  1–100 legs form one chain without loops. Names are case-sensitive, 1–10 English letters or spaces.

**Example**  `[[B,C],[A,B]] → C`

<details><summary>Hint 1</summary>

Which city never starts a leg?

</details>

<details><summary>Hint 2</summary>

Collect all the departure names first.

</details>

<details><summary>Hint 3</summary>

Scan arrivals for a name outside that set.

</details>

After your attempt · [Walkthrough](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Edge cases](TestCases.md)
