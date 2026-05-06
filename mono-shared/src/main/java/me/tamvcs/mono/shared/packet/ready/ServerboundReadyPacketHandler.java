package me.tamvcs.mono.shared.packet.ready;

import me.tamvcs.mono.shared.packet.PacketHandler;
import me.tamvcs.mono.shared.packet.ready.server.ServerboundPlayerInfoPacket;
import me.tamvcs.mono.shared.packet.ready.server.ServerboundPlayerPlaylistUpdatePacket;

/**
 * @author tamvcs
 */
public interface ServerboundReadyPacketHandler extends PacketHandler {
    void onPlaylistUpdate(ServerboundPlayerPlaylistUpdatePacket packet);
    void onPlayerInfo(ServerboundPlayerInfoPacket packet);
}
