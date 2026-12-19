# Boundary cases

Each expression should be true. Run [EdgeTests.java](EdgeTests.java) to check them.

- `s.eventualSafeNodes(new int[][]{{1,2},{1},{}}).equals(List.of(2))`
- `s.eventualSafeNodes(new int[][]{{1},{}}).equals(List.of(0,1))`
