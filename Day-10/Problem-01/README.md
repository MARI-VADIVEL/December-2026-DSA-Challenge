# 1475. Final Prices With a Special Discount in a Shop

Easy · First smaller-or-equal price · 15 minutes · [LeetCode](https://leetcode.com/problems/final-prices-with-a-special-discount-in-a-shop/)

For each item, subtract the first later price at most as large as its own. If there is no such price, pay full price.

**Constraints** — 1–500 prices, each from 1 to 1,000.

**Example** — [7,4,4,6] → [3,0,4,6]

## Progressive hints

<details><summary>Hint 1</summary>

Can one new price settle several earlier discounts?

</details>

<details><summary>Hint 2</summary>

Keep indices whose discount is still unknown.

</details>

<details><summary>Hint 3</summary>

Pop while the new price is at most the price at the top.

</details>

## After your attempt

[AI-assisted Java reference](Solution.java) · [Walkthrough](Explanation.md) · [Test cases](TestCases.md)
