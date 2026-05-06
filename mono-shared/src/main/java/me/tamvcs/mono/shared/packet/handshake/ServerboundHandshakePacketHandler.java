package me.tamvcs.mono.shared.packet.handshake;

import me.tamvcs.mono.shared.packet.PacketHandler;
import me.tamvcs.mono.shared.packet.handshake.server.ServerboundHandshakePacket;
import me.tamvcs.mono.shared.packet.handshake.server.ServerboundTestPacket;

/**
 * @author tamvcs
 */
public interface ServerboundHandshakePacketHandler extends PacketHandler {

    void onTestPacket(ServerboundTestPacket packet);

    void onHandshake(ServerboundHandshakePacket packet);

}
