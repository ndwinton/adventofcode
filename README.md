# Advent of Code

These are my solutions to the [Advent of Code](https://adventofcode.com)
challenges for 2021 onwards – or at least those I've got round to solving.
(For completeness, my 2020 solutions are
[in a different repository](https://github.com/ndwinton/aoc2020)).

They are all in [Kotlin](https://kotlinlang.org) and use a mixture of
approaches. Generally, I prefer to use immutable data structures and a
functional programming style, but you'll also find some OO, pure
procedural and mutable data in use too. Sometimes, that's just the simplest
way to solve the problem. And simple and understandable trumps "clever".
Having said that, some of the code might well be be over-complex for what
it's trying to do ...

There are usually some tests for each day's solution, although the final
arbiter of success is submission to the AoC site itself. I haven't included
my input files as you can get your own set from the site.

## Running

Requires a JDK 17+ to run Gradle (Gradle fetches JDK 21 for compiling if you don't have it).

```sh
./gradlew test                       # run all specs
./gradlew run --args="2025 8"        # run one day: YEAR DAY
```

Inputs are read from `inputs/YEAR/NN.txt` (or stdin if the file is missing).
To download one, set `AOC_SESSION` to the `session` cookie from adventofcode.com and run:

```sh
scripts/fetch-input.sh 2026 1
```

From 2026, each day is an `object` implementing `common.Day`, listed in
`aoc2026/Days2026.kt`. Starter files for a day and its spec are in `templates/`.
