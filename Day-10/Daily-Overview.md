# Monotonic stacks

Budget 150 minutes. Start with discounts, where an equal value immediately resolves a waiting index. Use prefix minima to find a wide ramp, then practice removing a larger choice only when enough inputs remain. Finish by counting subarrays and visible neighbors. For each solution, state what a pop proves before writing the loop.

## December 11 submissions

- [#1475 Final Prices With a Special Discount in a Shop](https://leetcode.com/submissions/detail/2214357618/)
- [#962 Maximum Width Ramp](https://leetcode.com/submissions/detail/2214368998/)
- [#1673 Find the Most Competitive Subsequence](https://leetcode.com/submissions/detail/2214428776/)
- [#907 Sum of Subarray Minimums](https://leetcode.com/submissions/detail/2214429322/)

## Interview revision

For #907, the subarrays of [2, 2] have minimums 2, 2 and 2. In the contribution formula, giving the length-two subarray to the rightmost minimum counts its 2 exactly once.

For December 12, trace a width-two sliding maximum over [4, 1, 3]. Explain why the index of 4 expires at the front of the deque and why 3 can remove 1 from the back. The two window maxima are 4 and 3.
