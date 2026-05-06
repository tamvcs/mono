package me.tamvcs.mono.shared.packet.login;

import me.tamvcs.mono.shared.packet.PacketHandler;
import me.tamvcs.mono.shared.packet.login.server.ServerboundLoginPacket;

/**
 * @author tamvcs
 */
public interface ServerboundLoginPacketHandler extends PacketHandler {
    void onLoginAttempt(ServerboundLoginPacket packet);
}
