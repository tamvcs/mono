package me.tamvcs.mono.shared.packet.handshake.server;

import lombok.Getter;
import me.tamvcs.mono.shared.packet.Packet;
import me.tamvcs.mono.shared.packet.handshake.ServerboundHandshakePacketHandler;

/**
 * @author tamvcs
 */
@Getter
public class ServerboundTestPacket implements Packet<ServerboundHandshakePacketHandler> {
    private final String string;

    public ServerboundTestPacket(String string) {
        this.string = string;
    }

    @Override
    public void handle(ServerboundHandshakePacketHandler handler) {
        handler.onTestPacket(this);
    }
}
