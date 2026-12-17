# #373 Find K Pairs with Smallest Sums

[Medium · LeetCode](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/) · Merge sorted pair-sum rows · 30 minutes

From two ascending arrays, return k pairs with the smallest sums. A pair uses one element from each array. Distinct index pairs may have equal values.

**Example**　[1,7,11] and [2,4,6], k = 3 → [[1,2],[1,4],[1,6]].

**Constraints**　Each array has 1–100,000 entries within ±10⁹. They are sorted. 1 ≤ k ≤ 10,000, with enough index pairs available.

## Progressive hints

<details><summary>Hint 1</summary>

Fix an index in the first array. How do the sums change as the second index increases?

</details>

<details><summary>Hint 2</summary>

Keep the first unused pair of each active row.

</details>

<details><summary>Hint 3</summary>

After taking the minimum, advance only that row. At most the first k rows need starting.

</details>

## After your attempt

[Dry run and explanation](Explanation.md) · [AI-assisted Java 17 reference](Solution.java) · [Test cases](TestCases.md)
