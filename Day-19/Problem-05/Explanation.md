# Remove Max Number of Edges to Keep Graph Fully Traversable

## First approach

Try each subset of edges and run two connectivity checks, keeping the smallest feasible subset. O(2^E × (V+E)) time and O(V+E) working space.

## Union Find

Suppose shared edges form k components. Keep V−k shared forest edges. Each traveler still needs k−1 private edges between those components. For a lower bound, take a spanning tree for each traveler in any feasible solution: their intersection is a shared forest with at most V−k edges. Their union needs at least 2(V−1)−(V−k) edges. The two-pass algorithm reaches that bound whenever both private phases connect.

## Dry run

Handle both type-3 edges first: each traveler now has the tree 1–2–3. The two private edges offer no new connection. Keep two of four and remove two.

## Complexity

O(V + E α(V)) amortized time and O(V) auxiliary space. α is the inverse Ackermann function.

## Interview rehearsal

Explain why processing a private edge early could waste a shared connection.

**Common mistake** · Two separate private phases need separate component states. A merge for Alice must not change Bob’s state.
