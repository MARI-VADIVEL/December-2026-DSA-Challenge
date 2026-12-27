#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
out=$(mktemp -d)
trap 'rm -rf "$out"' EXIT
for p in Problem-0{1..7}; do
  work="$out/$p"
  mkdir -p "$work"
  javac --release 17 -d "$work" "$p/Solution.java" "$p/EdgeTests.java" "$p/CrossCheck.java" "$p/BoundaryTest.java"
  for suite in EdgeTests CrossCheck BoundaryTest; do
    java -cp "$work" "$suite"
  done
  echo "$p: all suites passed"
done
