package me.tamvcs.mono.shared.packet.login.server;

import lombok.AllArgsConstructor;
import lombok.Getter;
import me.tamvcs.mono.shared.packet.Packet;
import me.tamvcs.mono.shared.packet.login.ServerboundLoginPacketHandler;

/**
 * @author tamvcs
 */
@Getter
@AllArgsConstructor
public class ServerboundLoginPacket implements Packet<ServerboundLoginPacketHandler> {
    private final String token;

    @Override
    public void handle(ServerboundLoginPacketHandler handler) {
        handler.onLoginAttempt(this);
    }
}
