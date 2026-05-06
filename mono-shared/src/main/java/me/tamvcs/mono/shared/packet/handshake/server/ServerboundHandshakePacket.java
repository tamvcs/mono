package me.tamvcs.mono.shared.packet.handshake.server;

import me.tamvcs.mono.shared.packet.Packet;
import me.tamvcs.mono.shared.packet.handshake.ServerboundHandshakePacketHandler;

/**
 * @author tamvcs
 */
public class ServerboundHandshakePacket implements Packet<ServerboundHandshakePacketHandler> {
    @Override
    public void handle(ServerboundHandshakePacketHandler handler) {
        handler.onHandshake(this);
    }
}
