package me.tamvcs.mono.shared.packet.login;

import me.tamvcs.mono.shared.packet.PacketStore;
import me.tamvcs.mono.shared.packet.login.server.ServerboundLoginPacket;

/**
 * @author tamvcs
 */
public class ServerboundLoginPacketStore extends PacketStore {
    @Override
    public void configure() {
        put(0, ServerboundLoginPacket.class);
    }
}
