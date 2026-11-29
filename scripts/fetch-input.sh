#!/usr/bin/env bash
# Download one day's puzzle input to inputs/YEAR/NN.txt (run from the repo root).
# Needs AOC_SESSION set to the "session" cookie from a logged-in adventofcode.com browser tab.
# Downloads only once per day, as the AoC site asks automated tools to do.
set -euo pipefail

year=${1:?usage: scripts/fetch-input.sh YEAR DAY}
day=${2:?usage: scripts/fetch-input.sh YEAR DAY}
: "${AOC_SESSION:?Set AOC_SESSION to your adventofcode.com session cookie}"

out=$(printf 'inputs/%d/%02d.txt' "$year" "$((10#$day))")
if [[ -s "$out" ]]; then
    echo "$out already exists"
    exit 0
fi

mkdir -p "$(dirname "$out")"
curl --fail --silent --show-error \
    --user-agent "github.com/ndwinton/adventofcode fetch-input.sh" \
    --cookie "session=$AOC_SESSION" \
    --output "$out" \
    "https://adventofcode.com/$year/day/$((10#$day))/input"
echo "Saved $out"
