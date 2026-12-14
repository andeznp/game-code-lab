# game-code-lab

A 12-week, hands-on lab for writing cleaner code and reviewing code better,
including code written by AI tools like Claude and Copilot.
Everything happens inside a small **Spring Boot backend for a game**: players,
inventory, leaderboard and combat.

## The plan

| Weeks | Topic | What you do |
|-------|-------|-------------|
| 1–3 | **Big O** | Compare slow and fast versions of everyday game code, time them, learn to spot slow patterns. |
| 4–7 | **Design principles** | Refactor intentionally messy game code, one principle per week (SRP, open/closed + Strategy, DRY/KISS/YAGNI, dependency injection). |
| 8–9 | **ADRs** | Write 3 short Architecture Decision Records for real choices in this project. |
| 10–12 | **Review practice** | Review AI-style pull requests with hidden problems, using a checklist you build along the way. |

Each week has a guide in `docs/` that explains the idea in plain language first,
then lists the exercises.

**Start here:** [Week 1 – Big O, an intro](docs/week-01-big-o/README.md)

## Running things

You need Java 21 and Maven (or open the folder in IntelliJ IDEA, which has both).

```bash
mvn test                                   # run all tests
mvn test -Dtest=Week01ExercisesTest        # run just this week's exercise tests
mvn spring-boot:run                        # start the game server on http://localhost:8080
curl http://localhost:8080/players/player42
```

Exercise tests **fail on purpose** until you finish the exercise. Making them
pass is how you know you're done.

## Project layout

```
src/main/java/com/gamecodelab/
  player/    the "real" game code (Player, PlayerService, PlayerController)
  week01/    week 1 exercises
src/test/java/...  tests, including the exercise tests
docs/        weekly guides (and later, your ADRs)
```

## Review checklist (you'll grow this every week)

- [ ] **Big O:** is there a loop inside a loop, or a `list.contains` / list search inside a loop?
