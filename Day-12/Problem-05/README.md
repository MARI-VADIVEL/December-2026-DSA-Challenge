# #3307 Find the K-th Character in String Game II

[Hard · LeetCode](https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/) · Trace a doubled string backward · 45 minutes

Begin with a. Each operation appends a copy of the current word. With operation 1, shift each letter of the appended copy forward by one, wrapping z to a. With operation 0, copy it unchanged. Return the one-based kth character.

**Example**　k = 6, operations = [1,0,1] → c

**Constraints**　1 ≤ k ≤ 10¹⁴. There are 1–100 binary operations and the final word covers k.

## Hints

<details><summary>Hint 1</summary>

Which half contains the requested position?

</details>

<details><summary>Hint 2</summary>

The bits of k−1 record the appended halves used on the path.

</details>

<details><summary>Hint 3</summary>

At bit i, add operations[i] only if that bit is set. Ignore later doublings.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
