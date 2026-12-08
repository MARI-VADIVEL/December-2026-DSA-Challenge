# Edge tests

Compile with `javac --release 17 Solution.java EdgeTests.java` and run `java EdgeTests`. Each expression below must be true.

1. `Arrays.equals(s.minInterval(new int[][]{{1,6},{2,3},{5,5}},new int[]{5,2,7,2}),new int[]{1,2,-1,2})`
2. `Arrays.equals(s.minInterval(new int[][]{{3,3}},new int[]{2,3,4}),new int[]{-1,1,-1})`
3. `Arrays.equals(s.minInterval(new int[][]{{1,10},{1,2}},new int[]{2,3,10}),new int[]{2,10,10})`
