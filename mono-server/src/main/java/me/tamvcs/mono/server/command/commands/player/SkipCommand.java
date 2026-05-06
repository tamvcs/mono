package me.tamvcs.mono.server.command.commands.player;

import me.tamvcs.mono.server.client.RemoteClient;
import me.tamvcs.mono.server.command.handler.BaseCommand;
import me.tamvcs.mono.server.command.handler.CommandContext;
import me.tamvcs.mono.server.command.handler.CommandResult;

import java.util.List;

/**
 * @author tamvcs
 */
public class SkipCommand extends BaseCommand {
    public SkipCommand() {
        super(List.of("skip"));

        setDescription("Get the player to skip the current video");
        setUsage("<client>");

        setMinArgs(1);
        setMaxArgs(1);

        addResolver(0, RemoteClient.class);
    }

    @Override
    public CommandResult onExecute(CommandContext context) {
        RemoteClient client = context.getAt(0, RemoteClient.class);
        client.skip();
        return CommandResult.OK;
    }
}
