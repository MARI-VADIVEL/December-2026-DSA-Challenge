#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
out=$(mktemp -d)
trap 'rm -rf "$out"' EXIT
for number in 01 02 03 04 05; do
  p="Problem-${number}"
  work="$out/$number"
  mkdir -p "$work"
  javac --release 17 -d "$work" "$p/Solution.java" "tests/Problem-${number}-Test.java" "$p/CrossCheck.java" "$p/BoundaryTest.java"
  for suite in Main CrossCheck BoundaryTest; do
    java -cp "$work" "$suite"
  done
  echo "$p: all suites passed"
done
