package me.tamvcs.mono.server.network.handler;

import me.tamvcs.jeorge.Inject;
import me.tamvcs.jeorge.Injector;
import me.tamvcs.mono.server.client.RemoteClient;
import me.tamvcs.mono.server.command.handler.CommandHandler;
import me.tamvcs.mono.server.network.connection.ClientConnection;
import me.tamvcs.mono.shared.packet.ready.ServerboundReadyPacketHandler;
import me.tamvcs.mono.shared.packet.ready.server.ServerboundPlayerInfoPacket;
import me.tamvcs.mono.shared.packet.ready.server.ServerboundPlayerPlaylistUpdatePacket;

/**
 * @author tamvcs
 */
public class DefaultServerboundReadyPacketHandler implements ServerboundReadyPacketHandler {
    private final RemoteClient client;
    private final ClientConnection connection;

    @Inject
    private CommandHandler commandHandler;

    public DefaultServerboundReadyPacketHandler(Injector injector, RemoteClient client, ClientConnection connection) {
        this.client = client;
        this.connection = connection;

        injector.injectMembers(this);
    }

    @Override
    public void onPlaylistUpdate(ServerboundPlayerPlaylistUpdatePacket packet) {
        client.setPlaylistInfo(packet.getPlaylistInfo());
    }

    @Override
    public void onPlayerInfo(ServerboundPlayerInfoPacket packet) {
        client.setPlayerInfo(packet.getPlayerInfo());
        commandHandler.execute("np " + client.getUniqueId());
    }
}
