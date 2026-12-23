#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
for p in Problem-0{1..5}; do
  out=$(mktemp -d)
  javac --release 17 -d "$out" "$p/Solution.java" "$p/EdgeTest.java"
  java -cp "$out" EdgeTest
  rm -rf "$out"
done
