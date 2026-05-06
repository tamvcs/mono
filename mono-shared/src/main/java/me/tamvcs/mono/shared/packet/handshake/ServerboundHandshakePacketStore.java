package me.tamvcs.mono.shared.packet.handshake;

import me.tamvcs.mono.shared.packet.PacketStore;
import me.tamvcs.mono.shared.packet.handshake.server.ServerboundHandshakePacket;
import me.tamvcs.mono.shared.packet.handshake.server.ServerboundTestPacket;

/**
 * @author tamvcs
 */
public class ServerboundHandshakePacketStore extends PacketStore {
    @Override
    public void configure() {
        put(0, ServerboundTestPacket.class);
        put(1, ServerboundHandshakePacket.class);
    }
}
