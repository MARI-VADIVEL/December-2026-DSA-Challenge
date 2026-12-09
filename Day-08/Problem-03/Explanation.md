# Delete the Middle Node of a Linked List

## Baseline

Count nodes, then walk again to the predecessor of index n/2. O(n) time and O(1) space, with two passes.

## Optimal approach and interview explanation

After t iterations slow has advanced t places and fast has advanced 2t. The loop makes floor(n/2) iterations. A dummy predecessor also allows deletion of the only node.

## Dry run

Start slow=4, fast=4. After one iteration slow=7, fast=8. After two, slow=8, fast=null, predecessor=7. Link 7 to 9.

## Complexity

O(n) time and O(1) auxiliary space.

## Common mistake

Stopping one iteration early removes the first middle in an even list.
