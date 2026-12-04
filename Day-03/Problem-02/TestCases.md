# Edge cases

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` from this directory. A successful run exits silently.

1. `partition(s, new int[]{3,2,0})`
2. `partition(s, new int[]{1,1,3})`
3. `partition(s, new int[]{0})`
4. `partition(s, new int[]{4,2,4,1,2,1})`

The checker verifies the parity boundary and compares sorted copies to confirm multiplicities.
