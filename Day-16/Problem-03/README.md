# #1642 Furthest Building You Can Reach

[Medium · LeetCode](https://leetcode.com/problems/furthest-building-you-can-reach/) · Reserve ladders for the largest climbs · 30 minutes

Travel from building zero in order. Downward and flat moves are free. Pay each rise with that many bricks or one ladder. Return the furthest reachable zero-based index.

**Example**　heights = [4,2,7,6,9,14,12], bricks = 5, ladders = 1 → 4.

**Constraints**　1–100,000 buildings with heights up to 1,000,000. Bricks range from 0 to 10⁹, and ladders from 0 to the number of buildings.

## Progressive hints

<details><summary>Hint 1</summary>

Consider how to allocate resources for a fixed prefix.

</details>

<details><summary>Hint 2</summary>

Swapping a ladder from a small rise to a larger rise saves bricks.

</details>

<details><summary>Hint 3</summary>

Tentatively give each rise a ladder. When too many rises have ladders, pay for the smallest.

</details>

## After your attempt

[Dry run and explanation](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
