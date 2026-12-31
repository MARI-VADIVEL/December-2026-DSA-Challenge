#!/bin/sh
set -eu
cd "$(dirname "$0")"
output=$(mktemp -d)
trap 'rm -rf "$output"' EXIT
for folder in Problem-*; do
    mkdir "$output/$folder"
    javac --release 17 -d "$output/$folder" ../Day-14/fixtures/TreeNode.java fixtures/*.java "$folder"/*.java
    for suite in EdgeTests CrossCheck CapacityTest PropertyTest; do
        if [ -f "$folder/$suite.java" ]; then
            echo "$folder $suite"
            java -cp "$output/$folder" "$suite"
        fi
    done
    echo "$folder passed"
done
