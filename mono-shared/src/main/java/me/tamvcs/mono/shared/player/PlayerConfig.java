package me.tamvcs.mono.shared.player;

import lombok.AllArgsConstructor;
import lombok.Value;
import lombok.With;

/**
 * @author tamvcs
 */
@With
@Value
@AllArgsConstructor
public class PlayerConfig {
    boolean color;
    boolean fullPixel;
    boolean textDithering;
}
