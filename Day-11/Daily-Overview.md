# Queues and deques

Budget 150 minutes. Trace timestamp expiry before implementing a queue in fixed storage. Then use two FIFOs to model turns. Finish by comparing a window whose width depends on its values with a fixed-width window whose maximum changes as items expire.

## December 12 review

All five queue and deque assignments earned accepted submissions (one Easy, three Medium and one Hard).

- [#933 Number of Recent Calls](https://leetcode.com/submissions/detail/2215480840/)
- [#622 Design Circular Queue](https://leetcode.com/submissions/detail/2215481531/)
- [#649 Dota2 Senate](https://leetcode.com/submissions/detail/2215481968/)
- [#1438 Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit](https://leetcode.com/submissions/detail/2215482538/)
- [#239 Sliding Window Maximum](https://leetcode.com/submissions/detail/2215483133/)

## Interview revision

For a width-two sliding maximum over [4, 1, 3], the index of 4 expires from the front. The new 3 removes 1 from the back because it is larger and expires later. Each index enters and leaves the deque at most once.

On December 13, move to recursion. Before coding the first exercise, write its base case, identify what gets smaller in each call, and trace the returned values on a three-element input.
