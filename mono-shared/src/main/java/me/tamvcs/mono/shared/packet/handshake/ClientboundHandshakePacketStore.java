package me.tamvcs.mono.shared.packet.handshake;

import me.tamvcs.mono.shared.packet.PacketStore;
import me.tamvcs.mono.shared.packet.handshake.client.ClientboundHandshakeResponsePacket;

/**
 * @author tamvcs
 */
public class ClientboundHandshakePacketStore extends PacketStore {
    @Override
    public void configure() {
        put(0, ClientboundHandshakeResponsePacket.class);
    }
}
