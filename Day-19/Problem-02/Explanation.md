# Redundant Connection

## First approach

Try deletions in reverse order and test connectivity with BFS. O(n²) time and O(n) space.

## Union Find

Process each edge with union find. The unique cycle becomes complete on its last edge in input order. All earlier cycle edges were needed to connect their endpoints when processed, so the failed join selects the required edge.

## Dry run

Join 1–2 and 3–4. Edge 2–3 combines the two pairs. Edge 1–4 finds one common root and is the answer.

## Complexity

O(n α(n)) amortized time and O(n) auxiliary space. α is the inverse Ackermann function.

## Interview rehearsal

Explain why original input order resolves the tie among edges on the cycle.

**Common mistake** · Vertex labels start at 1; reserve index n.
