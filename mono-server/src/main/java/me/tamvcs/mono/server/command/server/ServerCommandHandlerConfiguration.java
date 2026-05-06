package me.tamvcs.mono.server.command.server;

import me.tamvcs.mono.server.client.ClientService;
import me.tamvcs.mono.server.client.RemoteClient;
import me.tamvcs.mono.server.command.handler.CommandHandlerConfiguration;
import me.tamvcs.mono.server.command.server.resolvers.ClientResolver;

/**
 * @author tamvcs
 */
public class ServerCommandHandlerConfiguration extends CommandHandlerConfiguration {
    public ServerCommandHandlerConfiguration(ClientService clientService) {
        addResolver(RemoteClient.class, new ClientResolver(clientService));
    }
}
