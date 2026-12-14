package com.gamecodelab.week01;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.gamecodelab.player.Player;

/**
 * Exercise 3: who has the highest score?
 *
 * The slow version sorts the whole leaderboard just to read the first entry:
 * O(n log n). Your job: find the top player in a single pass, O(n).
 */
public class Ex3TopScorer {

    /** O(n log n): sorts everything, then takes the first one. */
    public static Player topScorerSlow(List<Player> players) {
        List<Player> sorted = new ArrayList<>(players);
        sorted.sort(Comparator.comparingInt(Player::score).reversed());
        return sorted.isEmpty() ? null : sorted.get(0);
    }

    /** Goal: O(n). Walk the list once and remember the best so far. Return null if empty. */
    public static Player topScorerFast(List<Player> players) {
        // TODO (exercise 3)
        throw new UnsupportedOperationException("Exercise 3: not done yet");
    }
}
