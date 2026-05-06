package me.tamvcs.mono.client.network.handler;

import lombok.AllArgsConstructor;
import me.tamvcs.jeorge.Injector;
import me.tamvcs.mono.client.network.NetworkHandler;
import me.tamvcs.mono.client.network.connection.ServerConnection;
import me.tamvcs.mono.shared.packet.ConnectionState;
import me.tamvcs.mono.shared.packet.login.ClientboundLoginPacketHandler;
import me.tamvcs.mono.shared.packet.login.client.ClientboundLoginFailedPacket;
import me.tamvcs.mono.shared.packet.login.client.ClientboundLoginResponsePacket;
import me.tamvcs.mono.shared.session.ClientSession;

import java.util.UUID;

/**
 * @author tamvcs
 */
@AllArgsConstructor
public class DefaultClientboundLoginPacketHandler implements ClientboundLoginPacketHandler {
    private final Injector injector;
    private final ServerConnection connection;

    @Override
    public void onLoginResponse(ClientboundLoginResponsePacket packet) {
        NetworkHandler networkHandler = injector.getDependency(NetworkHandler.class);

        ClientSession session = packet.getSession();
        networkHandler.setSession(session);

        String clientName = session.getName();
        UUID uniqueId = session.getUniqueId();

        connection.setPacketHandler(new DefaultClientboundReadyPacketHandler(injector, connection));
        connection.setConnectionState(ConnectionState.READY);

        connection.getLogger().info("Successfully logged in as '" + clientName + "' with id '" + uniqueId + "'!");
    }

    @Override
    public void onLoginFailed(ClientboundLoginFailedPacket packet) {
        connection.getLogger().severe("Failed to log in! Does the server token and the client token match?");
    }
}
