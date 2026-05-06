package me.tamvcs.mono.shared.packet.handshake.client;

import me.tamvcs.mono.shared.packet.Packet;
import me.tamvcs.mono.shared.packet.handshake.ClientboundHandshakePacketHandler;

/**
 * @author tamvcs
 */
public class ClientboundHandshakeResponsePacket implements Packet<ClientboundHandshakePacketHandler> {
    @Override
    public void handle(ClientboundHandshakePacketHandler handler) {
        handler.onHandshakeResponse(this);
    }
}
