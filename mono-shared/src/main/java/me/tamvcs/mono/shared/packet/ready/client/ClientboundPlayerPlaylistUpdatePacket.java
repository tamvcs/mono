package me.tamvcs.mono.shared.packet.ready.client;

import lombok.AllArgsConstructor;
import lombok.Getter;
import me.tamvcs.mono.shared.packet.Packet;
import me.tamvcs.mono.shared.packet.ready.ClientboundReadyPacketHandler;
import me.tamvcs.mono.shared.player.PlayerPlaylistInfo;

/**
 * @author tamvcs
 */
@Getter
@AllArgsConstructor
public class ClientboundPlayerPlaylistUpdatePacket implements Packet<ClientboundReadyPacketHandler> {
    private final PlayerPlaylistInfo playlistInfo;

    @Override
    public void handle(ClientboundReadyPacketHandler handler) {
        handler.onPlaylistUpdate(this);
    }
}
