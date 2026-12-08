# Edge tests

Compile with `javac --release 17 Solution.java EdgeTests.java` and run `java EdgeTests`. Each expression below must be true.

1. `Arrays.deepEquals(s.insert(new int[][]{{1,2},{4,5},{8,9}},new int[]{2,7}),new int[][]{{1,7},{8,9}})`
2. `Arrays.deepEquals(s.insert(new int[0][],new int[]{2,2}),new int[][]{{2,2}})`
3. `Arrays.deepEquals(s.insert(new int[][]{{2,3}},new int[]{5,6}),new int[][]{{2,3},{5,6}})`
4. `Arrays.deepEquals(s.insert(new int[][]{{4,5}},new int[]{1,2}),new int[][]{{1,2},{4,5}})`
