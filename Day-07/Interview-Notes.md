# Interview revision

- Compare [1,2] and [2,4] under the rules of #56, #435 and #986. State whether they merge, can both be scheduled, or produce a single-point intersection.
- Trace a nested interval: merging [1,10] and [2,3] keeps end 10. In scheduling, keeping [2,3] leaves more time for later intervals.
- For #1851, explain why an expired interval may stay inside the heap until it reaches the top. Show how duplicate queries recover their original positions.
