# Week 1 – Big O, an intro

## The idea in one minute

Big O answers one question: **when the game gets 10x more players, how much
slower does this code get?**

It doesn't measure seconds. It describes the *shape* of the growth.

| Big O | Name | Game example | 10x more data means… |
|-------|------|--------------|----------------------|
| `O(1)` | constant | Look up a player in a `HashMap` by name | about the same time |
| `O(n)` | linear | Walk the whole player list once | about 10x slower |
| `O(n log n)` | "n log n" | Sort the leaderboard | a bit more than 10x slower |
| `O(n²)` | quadratic | Compare every item with every other item | about **100x** slower |

The `n` is just "how many things" (players, items, enemies…).

### How to guess the Big O of code you're reading

1. **No loop over the data?** Probably `O(1)`.
2. **One loop over the data?** `O(n)`.
3. **A loop inside a loop over the same data?** `O(n²)`. 🚩
4. **Watch for hidden loops.** These look like one line but walk the whole list:
   `list.contains(x)`, `list.indexOf(x)`, `list.remove(x)`, `stream().filter(...).findFirst()`.
   Put one of these inside a loop and you have a hidden `O(n²)`.
5. **Sorting** (`list.sort`, `stream().sorted()`) is `O(n log n)`.

The most common fix is simple: **use a `HashMap` or `HashSet` instead of
searching a `List`.** Looking something up in a hash map or set is `O(1)`.

## Feel it first

Run `BigOStopwatch` (press Run on its `main()` in your IDE, or):

```bash
mvn -q compile exec:java -Dexec.mainClass=com.gamecodelab.week01.BigOStopwatch
```

The last row takes several seconds. Look at how the two columns grow as the
item count goes 1,000 → 10,000 → 50,000. One grows roughly 10x per step, the
other roughly 100x. Which is which?

## Exercises

Each exercise has a slow version that works and a fast version for you to write.
Check your work with `mvn test -Dtest=Week01ExercisesTest`.

### Exercise 1 – Find a player by name (`Ex1PlayerLookup`)
`findSlow` checks every player: `O(n)`. Fill the `playersByName` map in the
constructor, then make `findFast` a single map lookup: `O(1)`.

### Exercise 2 – Duplicate items in an inventory (`Ex2DuplicateItems`)
`hasDuplicateSlow` compares every item with every other item: `O(n²)`.
Write `hasDuplicateFast` in `O(n)` with a `HashSet`.
*Hint:* `set.add(x)` returns `false` if `x` was already in the set.

### Exercise 3 – Top scorer (`Ex3TopScorer`)
`topScorerSlow` sorts the whole leaderboard just to read the first entry:
`O(n log n)`. Write `topScorerFast` in one pass: `O(n)`.

### Exercise 4 – Review real code (`player/PlayerService`)
Pretend an AI assistant wrote `PlayerService` and you're reviewing its PR.

1. What's the Big O of `findByName`? Of `register`?
2. The game plans to call `findByName` on every incoming request. Why is that a problem with 1 million players?
3. Fix it so both methods are `O(1)`. Keep `PlayerServiceTest` green.
4. Bonus: what would you write in a short PR review comment? Write it as a note at the bottom of this file.

### After the exercises
Add the fast versions to `BigOStopwatch` and compare the numbers.

## Check yourself

- What's the Big O of `players.stream().filter(p -> p.score() > 100).count()`?
- A method loops over every enemy and, inside the loop, calls `allies.contains(enemy)` where `allies` is a `List`. What's the Big O? How would you fix it?
- Is `O(n²)` always bad? (Hint: what if `n` is never more than 10?)

## Your review notes
_(write here)_
