# Range Sum of BST

## Baseline

Scanning every node costs O(n) time and O(h) DFS space.

## Interview explanation

Every key to the left is strictly smaller. At or below low, the entire left subtree is outside the interval. The symmetric upper-bound check prunes the right subtree. Add each visited key that passes both inclusive tests.

## Dry run

At 8 add 8 and skip the right subtree. At 3 add 3 and skip its left subtree. At 6 add 6 and finish with 17.

## Complexity

O(h+r) time for height h and r matching keys. Outside keys visited lie along the two boundary search paths. O(h) auxiliary stack.

## Common mistake

Both endpoints count. With low equal to high a matching root is enough.
