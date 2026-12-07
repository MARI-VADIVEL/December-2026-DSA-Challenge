# Edge tests

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` in this folder. Each expression must be true.

1. `s.isPerfectSquare(49)`
2. `s.isPerfectSquare(1)`
3. `!s.isPerfectSquare(2)`
4. `s.isPerfectSquare(2147395600)`
5. `!s.isPerfectSquare(Integer.MAX_VALUE)`
