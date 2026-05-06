package me.tamvcs.mono.shared.packet.ready.client;

import lombok.AllArgsConstructor;
import lombok.Getter;
import me.tamvcs.mono.shared.packet.Packet;
import me.tamvcs.mono.shared.packet.ready.ClientboundReadyPacketHandler;
import me.tamvcs.mono.shared.player.PlayerConfig;

/**
 * @author tamvcs
 */
@Getter
@AllArgsConstructor
public class ClientboundPlayerConfigUpdatePacket implements Packet<ClientboundReadyPacketHandler> {
    private final PlayerConfig config;

    @Override
    public void handle(ClientboundReadyPacketHandler handler) {
        handler.onPlayerConfigUpdate(this);
    }
}
