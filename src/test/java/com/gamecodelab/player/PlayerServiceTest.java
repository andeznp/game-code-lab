package com.gamecodelab.player;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

/** These pass today. Keep them passing when you refactor PlayerService in exercise 4. */
class PlayerServiceTest {

    private final PlayerService service = new PlayerService();

    @Test
    void findsExistingPlayer() {
        assertThat(service.findByName("player10")).isPresent();
    }

    @Test
    void returnsEmptyForUnknownPlayer() {
        assertThat(service.findByName("ghost")).isEmpty();
    }

    @Test
    void rejectsDuplicateNames() {
        assertThatThrownBy(() -> service.register(new Player("player1", 0)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void registersNewPlayer() {
        int before = service.count();
        service.register(new Player("newbie", 0));
        assertThat(service.count()).isEqualTo(before + 1);
        assertThat(service.findByName("newbie")).isPresent();
    }
}
