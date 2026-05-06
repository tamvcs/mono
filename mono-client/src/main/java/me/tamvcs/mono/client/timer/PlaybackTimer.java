package me.tamvcs.mono.client.timer;

import javax.sound.sampled.DataLine;

/**
 * @author tamvcs
 */
public interface PlaybackTimer {

    void init();

    long elapsedMicros();

    static PlaybackTimer create() {
        return new StartPlaybackTimer();
    }

    static PlaybackTimer create(DataLine dataLine) {
        return new DataLinePlaybackTimer(dataLine);
    }

}
