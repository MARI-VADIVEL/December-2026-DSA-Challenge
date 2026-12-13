# Boundary cases

Each row is an executable expectation in [EdgeTests.java](EdgeTests.java).

- `s.kthCharacter(1,new int[]{1}) == 'a'`
- `s.kthCharacter(6,new int[]{1,0,1}) == 'c'`
- `s.kthCharacter(4,new int[]{1,0}) == 'b'`
- `s.kthCharacter(1L << 26, java.util.stream.IntStream.range(0,26).map(i -> 1).toArray()) == 'a'`
