# #1079 Letter Tile Possibilities

[Medium · LeetCode](https://leetcode.com/problems/letter-tile-possibilities/) · Choose from letter counts · 30 minutes

Count distinct nonempty strings you can form from the tiles. Use each tile at most once. Order matters.

**Example**　AAB → 8 (A, AA, AAB, AB, ABA, B, BA, BAA).

**Constraints**　1–7 uppercase English letters.

## Hints

<details><summary>Hint 1</summary>

Try counting prefixes directly, without storing finished strings.

</details>

<details><summary>Hint 2</summary>

Two A tiles give only one next-letter choice.

</details>

<details><summary>Hint 3</summary>

After choosing one letter, count that prefix, recurse, then restore its frequency.

</details>

## After your attempt

[Explanation and dry run](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
