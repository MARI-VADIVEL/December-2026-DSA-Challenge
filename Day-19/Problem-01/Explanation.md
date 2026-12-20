# Find if Path Exists in Graph

## First approach

For one query, BFS using adjacency lists is linear in V+E and uses O(V+E) space. It can also reconstruct a path if you store predecessors.

## Union Find

Start with singleton sets and join each edge. After any prefix, the sets are exactly its connected components: an edge either connects two components or stays inside one. Union by size and path halving keep later lookups cheap.

## Dry run

Join 0 and 1, then join their set to 2. Vertex 3 still represents itself. The roots for 0 and 3 differ, so return false.

## Complexity

O(V + E α(V)) amortized time and O(V) auxiliary space. α is the inverse Ackermann function.

## Interview rehearsal

For one query, discuss BFS. For many queries with edges arriving over time, explain how to reuse the sets.

**Common mistake** · Comparing immediate parents can give a false negative; compare roots.
