# Edge cases

Run `javac --release 17 Solution.java EdgeTests.java && java EdgeTests` from this directory. A successful run exits silently.

1. `s.canChange("_L_R","L__R")`
2. `!s.canChange("L_","_L")`
3. `!s.canChange("_R","R_")`
4. `!s.canChange("RL","LR")`
5. `!s.canChange("__","_L")`
6. `s.canChange("__","__")`
