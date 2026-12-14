package com.gamecodelab.player;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

/**
 * Keeps all players in memory.
 *
 * Week 1, exercise 4 asks you to review this class. It works, but it has a
 * performance problem that only shows up when the game gets popular.
 */
@Service
public class PlayerService {

    private final List<Player> players = new ArrayList<>();

    public PlayerService() {
        for (int i = 1; i <= 50_000; i++) {
            players.add(new Player("player" + i, (i * 37) % 10_000));
        }
    }

    public Optional<Player> findByName(String name) {
        for (Player p : players) {
            if (p.name().equals(name)) {
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }

    public void register(Player player) {
        if (findByName(player.name()).isPresent()) {
            throw new IllegalArgumentException("Name already taken: " + player.name());
        }
        players.add(player);
    }

    public int count() {
        return players.size();
    }
}
