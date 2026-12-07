# Edge tests

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` in this folder. Each expression must be true.

1. `s.smallestDivisor(new int[]{2,5,9},6) == 3`
2. `s.smallestDivisor(new int[]{2,5,9},3) == 9`
3. `s.smallestDivisor(new int[]{1,2},3) == 1`
4. `s.smallestDivisor(java.util.stream.IntStream.generate(() -> 1000000).limit(50000).toArray(),50000) == 1000000`
