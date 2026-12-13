# Boundary cases

Each row is an executable expectation in [EdgeTests.java](EdgeTests.java).

- `s.kthGrammar(1,1) == 0`
- `s.kthGrammar(4,6) == 0`
- `s.kthGrammar(3,2) == 1`
- `s.kthGrammar(30,1 << 29) == 1`
