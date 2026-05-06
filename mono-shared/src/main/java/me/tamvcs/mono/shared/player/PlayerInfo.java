package me.tamvcs.mono.shared.player;

import lombok.Value;

/**
 * @author tamvcs
 */
@Value
public class PlayerInfo {
    PlayerVideoInfo nowPlaying;
    boolean paused;
}
