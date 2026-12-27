# Interview notes

Record the invariant or recurrence, explain correctness, give time and space costs, and describe one boundary case.

## Trie revision

- Invariant: a node represents the prefix spelled by its path from the root. A terminal flag means that a complete word ends at that node; a prefix alone is not a word.
- Insertion and exact/prefix lookup take O(L) time for a word of length L with constant-time child access. At most L new nodes are allocated per insertion.
- A fixed 26-child array is simple for lowercase English letters but allocates slots for absent edges. A map stores only present edges and supports a wider alphabet, with lookup overhead.
- With wildcard lookup, branch only at wildcard characters; the visited states may grow exponentially in the number of wildcards, bounded by the reachable trie nodes.
- For grid word searches, combine a trie with DFS: abandon any path with no matching prefix, mark a cell during the call, then restore it when backtracking. Distinguish terminal deduplication from deleting prefixes that other words still use.
- Explain memory in terms of the number of distinct prefixes, not just the number of words. Test empty prefixes where allowed, words that are prefixes of other words, duplicate insertions, disjoint branches and failed lookups.

**Practice explanation:** Describe how the terminal flag separates a stored word from a valid prefix, then trace an insertion and a failed search through the same trie.
