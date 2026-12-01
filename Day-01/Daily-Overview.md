# Day 01 overview

Prepared Dec 1 for Dec 2. Assigned 7. Confirmed completed 0. Accepted 0/210 (0%). Pending IDs: 2341, 2441, 2150, 1282, 2364, 3160, 2306.

| Metric | Value |
|---|---|
| Mix | 2 Easy, 4 Medium, 1 Hard |
| Planned coding time | 195 minutes |
| Actual study time | Unreported |
| Reference validation | 28 reference checks and 4 learner-solution checks passed; Java 17 source and bytecode target |
| Commits before the evening review | 30 assistant commits plus the initial README on main |

Topics practiced, mistakes and weak areas await learner feedback. After practice, record the invariant you could explain independently and the first hint you needed. Carry unfinished IDs forward separately.

Run the suite with JDK 17+ and Python 3: `python Day-01/run_tests.py`. Each solution compiles independently. A failing assertion stops the run.

## December 1 setup-day review

All seven AI-assisted Java references were published before this review. New problem uploads during the review: 0. The commit target was already met with zero shortfall.

- **Learner evidence:** #2341 has a learner-provided sorting solution and four passing local checks. One problem attempted; LeetCode submission count and verdict unconfirmed. The other six have no recorded learner attempt.
- **Completion:** 0 confirmed completions, 0 verified or user-confirmed acceptances. All seven carry forward to Dec 2.
- **Technique:** Sorting places equal values together. Advancing past both members makes each pair disjoint. On a run of length r this yields floor(r/2) pairs.
- **Mistakes and weak areas:** None established from the available attempt. Hint use, confidence, study minutes and revision dates are unreported.
- **Interview revision:** Explain why the extra index increment is safe on [4,4,4] and how sorting affects the input.
- **Dec 2:** Start by submitting #2341, then attempt #2441 independently. Keep the same seven assignments and record individual verdicts as evidence arrives.
