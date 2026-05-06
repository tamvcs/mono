package me.tamvcs.mono.shared.player;

import lombok.Value;

/**
 * @author tamvcs
 */
@Value
public class PlayerVideoInfo {
    boolean isDefaultPlaylistVideo;
    String title;
    String videoId;

    public String getDisplayName() {
        return title + " (" + videoId + ")";
    }
}
