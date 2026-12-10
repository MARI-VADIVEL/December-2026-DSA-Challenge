# Stack practice

Five exercises, 150 minutes planned. Start with a stack of surviving letters. Next simulate a pop order, evaluate postfix arithmetic and remember run lengths. Finish by storing indices to measure a valid substring. Try each prompt before opening its hints.

## December 10 review

LeetCode verified all five stack exercises, covering one Easy, three Medium and one Hard.

- [#1544 Make The String Great](https://leetcode.com/submissions/detail/2213579418/)
- [#946 Validate Stack Sequences](https://leetcode.com/submissions/detail/2213592502/)
- [#150 Evaluate Reverse Polish Notation](https://leetcode.com/submissions/detail/2213598126/)
- [#1209 Remove All Adjacent Duplicates in String II](https://leetcode.com/submissions/detail/2213619470/)
- [#32 Longest Valid Parentheses](https://leetcode.com/submissions/detail/2213802045/)

## Interview revision

In #32, an unmatched closing parenthesis sets a boundary. Trace () ) () without the spaces: each valid run has length two. For the next session on monotonic stacks, trace [3, 3, 4] and explain why an equal value does not answer a strictly-greater query. Each index enters the stack once and leaves at most once, so the scan takes O(n) time.
