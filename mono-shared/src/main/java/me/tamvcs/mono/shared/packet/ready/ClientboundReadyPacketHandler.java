package me.tamvcs.mono.shared.packet.ready;

import me.tamvcs.mono.shared.packet.PacketHandler;
import me.tamvcs.mono.shared.packet.ready.client.*;

/**
 * @author tamvcs
 */
public interface ClientboundReadyPacketHandler extends PacketHandler {
    void onPlayerPlay(ClientboundPlayerPlayPacket packet);
    void onPlayerPause(ClientboundPlayerPausePacket packet);
    void onSkip(ClientboundPlayerSkipPacket packet);
    void onPlaylistUpdate(ClientboundPlayerPlaylistUpdatePacket packet);
    void onPlayerConfigUpdate(ClientboundPlayerConfigUpdatePacket packet);
}
