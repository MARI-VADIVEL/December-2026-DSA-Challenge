# HTML Entity Parser

## Starting approach

A one-replacement-at-a-time implementation that copies the entire string can take O(n²); rescanning decoded characters changes the result.

## Optimal algorithm

At each original index, try the six fixed tokens. Emit the mapped character and skip the token on success. Otherwise emit one original character. This handles adjacent ampersands too.

## Dry run

Input &amp;amp;lt; → match &amp;amp; at index 0 and emit &amp;. Copy the remaining l, t and semicolon literally. The result is &amp;lt;.

## Complexity

O(n) time because token count and maximum length are constant. O(1) working space excluding the O(n) output buffer and result.

## Interview explanation

Every input position is consumed once as part of a recognized token or as a literal. Replacements never become new input.

## Common mistake

A chain of replace calls can incorrectly decode &amp;amp;lt; twice.
