package me.tamvcs.mono.shared.packet.login;

import me.tamvcs.mono.shared.packet.PacketHandler;
import me.tamvcs.mono.shared.packet.login.client.ClientboundLoginFailedPacket;
import me.tamvcs.mono.shared.packet.login.client.ClientboundLoginResponsePacket;

/**
 * @author tamvcs
 */
public interface ClientboundLoginPacketHandler extends PacketHandler {
    void onLoginResponse(ClientboundLoginResponsePacket packet);

    void onLoginFailed(ClientboundLoginFailedPacket packet);
}
