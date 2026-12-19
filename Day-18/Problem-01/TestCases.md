# Boundary cases

Each expression should be true. Run [EdgeTests.java](EdgeTests.java) to check them.

- `s.destCity(List.of(List.of("B","C"),List.of("A","B"))).equals("C")`
- `s.destCity(List.of(List.of("A","a"))).equals("a")`
