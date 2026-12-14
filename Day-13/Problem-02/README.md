# #90 Subsets II

[Medium · LeetCode](https://leetcode.com/problems/subsets-ii/) · Skip equal sibling choices · 30 minutes

Return all distinct subsets of an integer array that may contain repeated values. Each position can be used once. Subset and answer order are flexible.

**Example**　[2,1,2] → [[],[1],[1,2],[1,2,2],[2],[2,2]].

**Constraints**　1–10 values in [−10,10].

## Hints

<details><summary>Hint 1</summary>

Sort a copy so equal values become neighbors.

</details>

<details><summary>Hint 2</summary>

At each call, the current path already represents one answer.

</details>

<details><summary>Hint 3</summary>

Skip equal neighbors only when both are candidates for this same decision.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
