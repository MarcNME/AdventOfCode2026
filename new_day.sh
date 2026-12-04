#!/usr/bin/env bash
# Usage: ./new_day.sh <day number>
# Creates src/main/kotlin/days/DayNN.kt from the template and empty input files.
set -euo pipefail

if [[ $# -ne 1 || ! $1 =~ ^[0-9]+$ ]]; then
    echo "Usage: $0 <day number>" >&2
    exit 1
fi

cd "$(dirname "$0")"

day=$(printf "%02d" "$((10#$1))")
template="src/main/kotlin/days/Day00.template"
target="src/main/kotlin/days/Day${day}.kt"

if [[ -e $target ]]; then
    echo "$target already exists, not overwriting"
else
    sed -e "/\/\/TODO: Change class name/d" \
        -e "s/\`Day00\.template\`/Day${day}/" \
        -e "s/day00/day${day}/g" \
        "$template" > "$target"
    echo "Created $target"
fi

mkdir -p inputs
for file in "inputs/day${day}_example.txt" "inputs/day${day}.txt"; do
    if [[ -e $file ]]; then
        echo "$file already exists"
    else
        touch "$file"
        echo "Created $file"
    fi
done
