package me.tamvcs.mono.shared.packet.login.client;

import me.tamvcs.mono.shared.packet.Packet;
import me.tamvcs.mono.shared.packet.login.ClientboundLoginPacketHandler;

/**
 * @author tamvcs
 */
public class ClientboundLoginFailedPacket implements Packet<ClientboundLoginPacketHandler> {
    @Override
    public void handle(ClientboundLoginPacketHandler handler) {
        handler.onLoginFailed(this);
    }
}
