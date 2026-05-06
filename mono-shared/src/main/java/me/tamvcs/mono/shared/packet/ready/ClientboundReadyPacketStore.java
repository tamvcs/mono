package me.tamvcs.mono.shared.packet.ready;

import me.tamvcs.mono.shared.packet.PacketStore;
import me.tamvcs.mono.shared.packet.ready.client.*;

/**
 * @author tamvcs
 */
public class ClientboundReadyPacketStore extends PacketStore {
    @Override
    public void configure() {
        put(0, ClientboundPlayerPlayPacket.class);
        put(1, ClientboundPlayerPausePacket.class);
        put(2, ClientboundPlayerPlaylistUpdatePacket.class);
        put(3, ClientboundPlayerSkipPacket.class);
        put(4, ClientboundPlayerConfigUpdatePacket.class);
    }
}
