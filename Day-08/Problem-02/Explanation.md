# Intersection of Two Linked Lists

## Baseline

Store references from A in a set and scan B for its first match. O(m+n) time and O(m) space.

## Optimal approach and interview explanation

Switching heads makes each pointer traverse both unique prefixes before their final shared suffix. When there is no intersection they meet at null. Reference equality also handles shared heads.

## Dry run

Pointer pairs by step, using S and T for shared nodes 7 and 9: (4,2), (S,3), (T,S), (null,T), (2,null), (3,4), (S,S).

## Complexity

O(m+n) time and O(1) auxiliary space.

## Common mistake

Comparing val can report an intersection between two distinct lists.
