package com.gamecodelab.week01;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import com.gamecodelab.player.Player;

/**
 * These tests FAIL until you finish the exercises. That is expected.
 * Run them with:  mvn test -Dtest=Week01ExercisesTest
 */
class Week01ExercisesTest {

    private static List<Player> manyPlayers(int n) {
        List<Player> players = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            players.add(new Player("player" + i, (i * 37) % 10_000));
        }
        return players;
    }

    // ---- Exercise 1 ----

    @Test
    void ex1_findsPlayerByName() {
        Ex1PlayerLookup lookup = new Ex1PlayerLookup(manyPlayers(100));
        assertThat(lookup.findFast("player42")).isEqualTo(new Player("player42", (42 * 37) % 10_000));
        assertThat(lookup.findFast("nobody")).isNull();
    }

    @Test
    void ex1_isFastEvenWithManyPlayers() {
        Ex1PlayerLookup lookup = new Ex1PlayerLookup(manyPlayers(200_000));
        assertTimeoutPreemptively(Duration.ofMillis(500), () -> {
            for (int i = 0; i < 100_000; i++) {
                lookup.findFast("player199999");
            }
        });
    }

    // ---- Exercise 2 ----

    @Test
    void ex2_detectsDuplicates() {
        assertThat(Ex2DuplicateItems.hasDuplicateFast(List.of("sword", "shield", "potion"))).isFalse();
        assertThat(Ex2DuplicateItems.hasDuplicateFast(List.of("sword", "potion", "sword"))).isTrue();
        assertThat(Ex2DuplicateItems.hasDuplicateFast(List.of())).isFalse();
    }

    @Test
    void ex2_isFastEvenWithHugeInventory() {
        List<String> items = new ArrayList<>();
        for (int i = 0; i < 200_000; i++) {
            items.add("item" + i);
        }
        assertTimeoutPreemptively(Duration.ofMillis(500),
                () -> assertThat(Ex2DuplicateItems.hasDuplicateFast(items)).isFalse());
    }

    // ---- Exercise 3 ----

    @Test
    void ex3_findsTopScorer() {
        List<Player> players = List.of(new Player("ana", 50), new Player("bo", 90), new Player("cy", 70));
        assertThat(Ex3TopScorer.topScorerFast(players)).isEqualTo(new Player("bo", 90));
        assertThat(Ex3TopScorer.topScorerFast(List.of())).isNull();
    }
}
