# #841 Keys and Rooms

[Medium · LeetCode](https://leetcode.com/problems/keys-and-rooms/) · Directed reachability · 30 minutes

Starting in room zero, collect each room’s keys and decide whether every room can be opened.

**Constraints**  There are 2–1000 rooms and at most 3000 keys. Each key is a valid room index and is unique within its room.

**Example**  `[[1],[0,2],[]] → true`

<details><summary>Hint 1</summary>

Keys represent directed edges.

</details>

<details><summary>Hint 2</summary>

Record which rooms you have discovered.

</details>

<details><summary>Hint 3</summary>

Push a room only when its visited flag first changes.

</details>

**After your attempt** · [Walkthrough](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Tests](TestCases.md)
