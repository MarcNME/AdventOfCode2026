#!/usr/bin/env bash
# Usage: ./new_day.sh <day number>
# Creates src/main/kotlin/days/DayNN.kt from the Day00 template, registers it in
# Day.getAllDays() and creates empty input files.
set -euo pipefail

if [[ $# -ne 1 || ! $1 =~ ^[0-9]+$ ]]; then
    echo "Usage: $0 <day number>" >&2
    exit 1
fi

cd "$(dirname "$0")"

day=$(printf "%02d" "$((10#$1))")
days_dir="src/main/kotlin/days"
template="$days_dir/Day00.kt"
target="$days_dir/Day${day}.kt"
registry="$days_dir/Day.kt"

if [[ ! -f $template ]]; then
    echo "Template $template not found" >&2
    exit 1
fi

# Treat an empty file (e.g. left over from a failed run) as missing
if [[ -s $target ]]; then
    echo "$target already exists, not overwriting"
else
    tmp=$(mktemp)
    trap 'rm -f "$tmp"' EXIT
    sed -e '/\/\/ *TODO: Change class name/d' \
        -e '/\/\/ *TODO: Change used input files/d' \
        -e "s/\bDay00\b/Day${day}/g" \
        -e "s/day00/day${day}/g" \
        "$template" > "$tmp"
    mv "$tmp" "$target"
    echo "Created $target"
fi

# Register the day in Day.getAllDays()
if grep -q "Day${day}()" "$registry"; then
    echo "Day${day} already registered in $registry"
else
    # Insert after the last DayNN() entry in the list
    last=$(grep -n 'Day[0-9][0-9]*(),' "$registry" | tail -n1 | cut -d: -f1)
    if [[ -z $last ]]; then
        echo "Could not find day list in $registry, add Day${day}() manually" >&2
    else
        indent=$(sed -n "${last}p" "$registry" | sed -E 's/^([[:space:]]*).*/\1/')
        sed -i "${last}a\\
${indent}Day${day}()," "$registry"
        echo "Registered Day${day} in $registry"
    fi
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
