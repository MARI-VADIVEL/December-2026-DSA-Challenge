# Determine if Two Events Have Conflict

## Starting approach

Mark all occupied minutes of one event and scan the other. O(M) time and space over M minutes in a day.

## Optimal approach and interview explanation

An overlap exists exactly when each event starts by the time the other ends. Both comparisons must allow equality.

## Dry run

09:15 is before 10:20. The second start 10:00 equals the first end. Both comparisons hold, so 10:00 is shared.

## Time and space complexity

O(1) time and O(1) space for fixed five-character timestamps.

## Common mistake

Strict inequalities miss touching events. Check both directions when input order varies.
