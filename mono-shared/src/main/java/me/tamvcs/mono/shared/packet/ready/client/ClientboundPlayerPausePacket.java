package me.tamvcs.mono.shared.packet.ready.client;

import me.tamvcs.mono.shared.packet.Packet;
import me.tamvcs.mono.shared.packet.ready.ClientboundReadyPacketHandler;

/**
 * @author tamvcs
 */
public class ClientboundPlayerPausePacket implements Packet<ClientboundReadyPacketHandler> {
    @Override
    public void handle(ClientboundReadyPacketHandler handler) {
        handler.onPlayerPause(this);
    }
}
