package me.tamvcs.mono.shared.packet.handshake;

import me.tamvcs.mono.shared.packet.PacketHandler;
import me.tamvcs.mono.shared.packet.handshake.client.ClientboundHandshakeResponsePacket;

/**
 * @author tamvcs
 */
public interface ClientboundHandshakePacketHandler extends PacketHandler {
    void onHandshakeResponse(ClientboundHandshakeResponsePacket packet);
}
