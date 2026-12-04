# Edge cases

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` from this directory. A successful run exits silently.

1. `s.maxDistance(new int[]{8,4,2},new int[]{9,5,5,3})==1`
2. `s.maxDistance(new int[]{2},new int[]{2,2,2})==2`
3. `s.maxDistance(new int[]{9},new int[]{1,1})==0`
4. `s.maxDistance(new int[]{9,9,1},new int[]{2})==0`
