package com.gamecodelab.player;

/** A player in our game. Records give us equals/hashCode/toString for free. */
public record Player(String name, int score) {
}
