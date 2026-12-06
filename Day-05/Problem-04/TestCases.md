# Edge tests

From this directory run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests`. A successful run exits silently. Each assertion below must hold.

1. `s.waysToSplitArray(new int[]{4,-2,2}) == 2`
2. `s.waysToSplitArray(new int[]{-5,-1}) == 0`
3. `s.waysToSplitArray(new int[]{0,0}) == 1`
4. `s.waysToSplitArray(java.util.stream.IntStream.generate(() -> 100000).limit(100000).toArray()) == 50000`
