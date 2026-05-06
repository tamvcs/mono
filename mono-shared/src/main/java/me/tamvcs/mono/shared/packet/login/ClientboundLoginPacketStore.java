package me.tamvcs.mono.shared.packet.login;

import me.tamvcs.mono.shared.packet.PacketStore;
import me.tamvcs.mono.shared.packet.login.client.ClientboundLoginFailedPacket;
import me.tamvcs.mono.shared.packet.login.client.ClientboundLoginResponsePacket;

/**
 * @author tamvcs
 */
public class ClientboundLoginPacketStore extends PacketStore {
    @Override
    public void configure() {
        put(0, ClientboundLoginResponsePacket.class);
        put(1, ClientboundLoginFailedPacket.class);
    }
}
