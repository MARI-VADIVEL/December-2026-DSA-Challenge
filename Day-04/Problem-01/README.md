# 2379. Minimum Recolors to Get K Consecutive Black Blocks

[Open on LeetCode](https://leetcode.com/problems/minimum-recolors-to-get-k-consecutive-black-blocks/) · Easy · 15 minutes · Count within a fixed window

Recolor individual white blocks black. Find the fewest recolors that make some run of k consecutive blocks black.

**Constraints** · 1 ≤ k ≤ length ≤ 100. Each block is B or W.

**Example** · blocks = "WWBBW", k = 3 → 1

<details><summary>Hint 1</summary>

For a chosen interval, which blocks must change?

</details>

<details><summary>Hint 2</summary>

Slide one position. Update the white count using only the entering and leaving blocks.

</details>

After your attempt: [Algorithm and dry run](Explanation.md) · [AI-assisted Java reference](Solution.java) · [Edge tests](TestCases.md)
