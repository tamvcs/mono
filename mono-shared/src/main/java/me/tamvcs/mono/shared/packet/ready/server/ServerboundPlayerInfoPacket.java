package me.tamvcs.mono.shared.packet.ready.server;

import lombok.AllArgsConstructor;
import lombok.Getter;
import me.tamvcs.mono.shared.packet.Packet;
import me.tamvcs.mono.shared.packet.ready.ServerboundReadyPacketHandler;
import me.tamvcs.mono.shared.player.PlayerInfo;

/**
 * @author tamvcs
 */
@Getter
@AllArgsConstructor
public class ServerboundPlayerInfoPacket implements Packet<ServerboundReadyPacketHandler> {
    private final PlayerInfo playerInfo;

    @Override
    public void handle(ServerboundReadyPacketHandler handler) {
        handler.onPlayerInfo(this);
    }
}
