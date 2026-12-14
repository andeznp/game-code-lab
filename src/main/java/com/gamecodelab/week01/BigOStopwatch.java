package com.gamecodelab.week01;

import java.util.ArrayList;
import java.util.List;

import com.gamecodelab.player.Player;

/**
 * Run this class's main method to FEEL the difference between O(n) and O(n^2).
 * Watch how the time grows each time the input gets 10x bigger.
 *
 *   mvn -q compile exec:java -Dexec.mainClass=com.gamecodelab.week01.BigOStopwatch
 *
 * (or just press "Run" on main() in your IDE)
 */
public class BigOStopwatch {

    public static void main(String[] args) {
        System.out.printf("%-10s %-22s %-22s%n", "items", "duplicates O(n^2) ms", "lookup x1000 O(n) ms");
        for (int n : new int[] {1_000, 10_000, 50_000}) {
            List<String> items = new ArrayList<>();
            List<Player> players = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                items.add("item" + i);
                players.add(new Player("player" + i, i));
            }

            long t0 = System.nanoTime();
            Ex2DuplicateItems.hasDuplicateSlow(items);
            long dupMs = (System.nanoTime() - t0) / 1_000_000;

            Ex1PlayerLookup lookup = new Ex1PlayerLookup(players);
            t0 = System.nanoTime();
            for (int i = 0; i < 1_000; i++) {
                lookup.findSlow("player" + (n - 1));
            }
            long lookupMs = (System.nanoTime() - t0) / 1_000_000;

            System.out.printf("%-10d %-22d %-22d%n", n, dupMs, lookupMs);
        }
        System.out.println();
        System.out.println("Now finish exercises 1 and 2, add the fast versions here, and compare.");
    }
}
