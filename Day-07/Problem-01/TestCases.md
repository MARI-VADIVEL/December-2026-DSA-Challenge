# Edge tests

Compile with `javac --release 17 Solution.java EdgeTests.java` and run `java EdgeTests`. Each expression below must be true.

1. `Arrays.equals(s.relativeSortArray(new int[]{4,2,4,1,3},new int[]{4,3}),new int[]{4,4,3,1,2})`
2. `Arrays.equals(s.relativeSortArray(new int[]{0,1000,0},new int[]{1000}),new int[]{1000,0,0})`
3. `Arrays.equals(s.relativeSortArray(new int[]{7},new int[]{7}),new int[]{7})`
