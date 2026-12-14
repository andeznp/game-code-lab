package com.gamecodelab.week01;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.gamecodelab.player.Player;

/**
 * Exercise 1: find a player by name.
 *
 * The slow version walks the whole list: O(n).
 * Your job: make the fast version O(1) per lookup by using a Map.
 */
public class Ex1PlayerLookup {

    private final List<Player> players;
    private final Map<String, Player> playersByName = new HashMap<>();

    public Ex1PlayerLookup(List<Player> players) {
        this.players = players;
        // TODO (exercise 1): fill playersByName so findFast can use it.
    }

    /** O(n): checks players one by one until it finds a match. */
    public Player findSlow(String name) {
        for (Player p : players) {
            if (p.name().equals(name)) {
                return p;
            }
        }
        return null;
    }

    /** Goal: O(1). Return the player with this name, or null. */
    public Player findFast(String name) {
        // TODO (exercise 1): replace this with a Map lookup.
        throw new UnsupportedOperationException("Exercise 1: not done yet");
    }
}
