package me.tamvcs.mono.server.jeorge;

import lombok.AllArgsConstructor;
import me.tamvcs.jeorge.Binder;
import me.tamvcs.mono.server.Server;
import me.tamvcs.mono.server.client.ClientService;
import me.tamvcs.mono.server.client.session.SessionService;
import me.tamvcs.mono.server.command.handler.CommandHandler;
import me.tamvcs.mono.server.data.ServerConfig;
import me.tamvcs.mono.server.network.connection.ConnectionService;
import me.tamvcs.mono.server.network.netty.NetworkHandler;
import me.tamvcs.mono.server.player.VideoService;

import java.util.logging.Logger;

/**
 * @author tamvcs
 */
@AllArgsConstructor
public class ServerBinder extends Binder {

    private final Server server;
    private final Logger logger;
    private final SessionService sessionService;
    private final ConnectionService connectionService;
    private final ClientService clientService;
    private final NetworkHandler networkHandler;
    private final VideoService videoService;
    private final CommandHandler commandHandler;
    private final ServerConfig config;

    @Override
    public void configure() {
        bind(Server.class, server);
        bind(Logger.class, logger);
        bind(SessionService.class, sessionService);
        bind(ConnectionService.class, connectionService);
        bind(ClientService.class, clientService);
        bind(NetworkHandler.class, networkHandler);
        bind(VideoService.class, videoService);
        bind(CommandHandler.class, commandHandler);
        bind(ServerConfig.class, config);
    }

}
