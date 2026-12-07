# Edge tests

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` in this folder. Each expression must be true.

1. `s.singleNonDuplicate(new int[]{1,1,3,4,4,8,8}) == 3`
2. `s.singleNonDuplicate(new int[]{7}) == 7`
3. `s.singleNonDuplicate(new int[]{1,2,2}) == 1`
4. `s.singleNonDuplicate(new int[]{1,1,2}) == 2`
