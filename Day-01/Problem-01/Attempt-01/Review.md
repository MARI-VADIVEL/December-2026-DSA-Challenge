# Sorting approach review

Sorting makes equal values consecutive. In a run of length r, taking disjoint adjacent pairs gives floor(r/2), the maximum possible. The extra index increment consumes the second member.

For [4,4,4,4], the scan pairs indices 0–1 and 2–3. For [4,4,4], the last 4 remains. Sorting takes O(n log n) time and changes the input order. If order must be preserved, sort a clone or use the bounded-value parity approach.

The same regression checks run against this code and the AI reference. [LeetCode accepted #2341](https://leetcode.com/submissions/detail/2207224641/).
