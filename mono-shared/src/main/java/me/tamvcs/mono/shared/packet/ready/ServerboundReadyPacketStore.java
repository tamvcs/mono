package me.tamvcs.mono.shared.packet.ready;

import me.tamvcs.mono.shared.packet.PacketStore;
import me.tamvcs.mono.shared.packet.ready.server.ServerboundPlayerInfoPacket;
import me.tamvcs.mono.shared.packet.ready.server.ServerboundPlayerPlaylistUpdatePacket;

/**
 * @author tamvcs
 */
public class ServerboundReadyPacketStore extends PacketStore {
    @Override
    public void configure() {
        put(0, ServerboundPlayerPlaylistUpdatePacket.class);
        put(1, ServerboundPlayerInfoPacket.class);
    }
}
