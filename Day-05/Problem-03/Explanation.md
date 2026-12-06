# XOR Queries of a Subarray

## Starting approach

Scan each queried range: O(nq) worst-case time and O(1) extra space beyond answers.

## Algorithm and interview explanation

prefix[r+1] contains every term through r. XOR with prefix[l] cancels exactly the terms before l. Each inclusive range then costs one XOR.

## Dry run

Prefix values are [0,2,5,6]. For [1,2] use 6 XOR 2 = 4. For [0,0] use 2 XOR 0 = 2.

## Time and space

O(n+q) time and O(n) auxiliary space plus O(q) returned values.

## Common mistake

Using prefix[r] drops the last queried value.
