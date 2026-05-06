package me.tamvcs.mono.client.network.handler;

import me.tamvcs.jeorge.Injector;
import me.tamvcs.mono.client.data.ClientConfig;
import me.tamvcs.mono.client.network.connection.ServerConnection;
import me.tamvcs.mono.shared.packet.ConnectionState;
import me.tamvcs.mono.shared.packet.handshake.ClientboundHandshakePacketHandler;
import me.tamvcs.mono.shared.packet.handshake.client.ClientboundHandshakeResponsePacket;
import me.tamvcs.mono.shared.packet.login.server.ServerboundLoginPacket;

/**
 * @author tamvcs
 */
public class DefaultClientboundHandshakePacketHandler implements ClientboundHandshakePacketHandler {
    private final Injector injector;
    private final ServerConnection connection;

    private final ClientConfig.LoginCredentials loginCredentials;

    public DefaultClientboundHandshakePacketHandler(Injector injector, ServerConnection connection) {
        this.injector = injector;
        this.connection = connection;

        this.loginCredentials = injector.getDependency(ClientConfig.class).getLoginCredentials();
    }

    @Override
    public void onHandshakeResponse(ClientboundHandshakeResponsePacket packet) {
        connection.setPacketHandler(new DefaultClientboundLoginPacketHandler(injector, connection));
        connection.setConnectionState(ConnectionState.LOGIN);

        connection.getLogger().info("Attempting login with credentials...");
        connection.sendPacket(new ServerboundLoginPacket(
                loginCredentials.getToken()
        ));
    }
}
