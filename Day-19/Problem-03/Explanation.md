# Number of Operations to Make Network Connected

## First approach

Count components with BFS and adjacency lists in O(V+E) time and O(V+E) space.

## Union Find

Reject E < V−1. If c components remain, a spanning forest uses V−c cables, leaving E−(V−c) spare. The initial check guarantees at least c−1 spares. Each move can join only two components, so c−1 is tight.

## Dry run

The triangle uses two forest edges and has one spare. Computer 3 forms a second component. Move the spare 1–2 cable to 2–3; one move suffices.

## Complexity

O(V + E α(V)) amortized time and O(V) auxiliary space. α is the inverse Ackermann function.

## Interview rehearsal

Derive the lower bound and show there are enough spare cables to attain it.

**Common mistake** · A failed join identifies a spare cable, not another merge.
