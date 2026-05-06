package me.tamvcs.mono.shared.player;

import lombok.Value;

import java.util.List;

/**
 * @author tamvcs
 */
@Value
public class PlayerPlaylistInfo {
    List<PlayerVideoInfo> videos;
}
