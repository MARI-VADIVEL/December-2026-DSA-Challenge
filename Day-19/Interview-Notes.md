# What does a failed join tell you?

In #684 it identifies the requested redundant edge. In #1319 it identifies a cable you could move. In #1579, an edge can be redundant for one traveler yet useful to the other, so build their shared forest first.

Trace joins (0,1), (2,3), (0,2). Vertex 3 can still point to 2 when the root is 0. Explain how path halving shortens that chain while preserving every connectivity answer.
