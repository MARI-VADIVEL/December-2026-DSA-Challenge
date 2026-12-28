#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
out=$(mktemp -d)
trap 'rm -rf "$out"' EXIT
for p in Problem-0{1..7}; do
  mkdir -p "$out/$p"
  javac --release 17 -d "$out/$p" "$p"/{Solution,EdgeTests,CrossCheck,BoundaryTest}.java
  for suite in EdgeTests CrossCheck BoundaryTest; do
    echo "$p $suite"
    java -cp "$out/$p" "$suite"
  done
done
