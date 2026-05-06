package me.tamvcs.mono.shared.packet.login.client;

import lombok.AllArgsConstructor;
import lombok.Getter;
import me.tamvcs.mono.shared.packet.Packet;
import me.tamvcs.mono.shared.packet.login.ClientboundLoginPacketHandler;
import me.tamvcs.mono.shared.session.ClientSession;

/**
 * @author tamvcs
 */
@Getter
@AllArgsConstructor
public class ClientboundLoginResponsePacket implements Packet<ClientboundLoginPacketHandler> {
    private final ClientSession session;

    @Override
    public void handle(ClientboundLoginPacketHandler handler) {
        handler.onLoginResponse(this);
    }
}
