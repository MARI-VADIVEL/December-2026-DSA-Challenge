# Minimum Number of Vertices to Reach All Nodes

## First approach

Try every subset and traverse from its members. O(2^V × (V+E)) time and O(V+E) working space with a graph representation.

## Algorithm and correctness

Every zero-indegree vertex must be chosen. Trace incoming edges backward from any other vertex. A finite DAG cannot repeat a vertex along that trace, so a source must be reached. Thus all sources together suffice.

## Dry run

Mark 2, 2 and 3 as destinations. Scanning 0–4 leaves 0, 1 and the isolated vertex 4.

## Complexity

O(V+E) time and O(V) auxiliary space. E counts edges and V counts vertices.

## Interview rehearsal

Explain both necessity and sufficiency. Where does the DAG guarantee enter the proof?

**Common mistake** · Counting outgoing edges gives sinks instead of sources.
