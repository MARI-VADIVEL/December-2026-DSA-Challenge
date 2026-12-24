# Jump Game

Scan only reachable indices and maintain the farthest reachable position.

## Dry run
[2,3,1,1,4]: reach becomes 2 then 4, true.

## Complexity
O(n) time, O(1) space.

## Correctness

Before processing index `i`, every position up through `reach` is reachable: a jump of at most its stated length can land at each intermediate position. If `i <= reach`, taking a jump there extends this contiguous prefix to at least `i + nums[i]`. If `i > reach`, no previously reachable index can reach it or cross it, so the scan must stop.

Example: [3,2,1,0,4] reaches indices 0–3 and cannot cross index 3. Merely taking the largest jump at the current index is not a safe approach.

The BFS oracle treats indices as vertices and legal jumps as edges; it verifies the reachability result independently.
