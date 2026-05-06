package me.tamvcs.mono.server.command.commands.player.toggle;

import me.tamvcs.jeorge.Inject;
import me.tamvcs.mono.server.client.ClientService;
import me.tamvcs.mono.server.client.RemoteClient;
import me.tamvcs.mono.server.command.handler.BaseCommand;
import me.tamvcs.mono.server.command.handler.CommandContext;
import me.tamvcs.mono.server.command.handler.CommandResult;
import me.tamvcs.mono.shared.player.PlayerConfig;

import java.util.List;

/**
 * @author tamvcs
 */
public class ToggleTextDitheringCommand extends BaseCommand {

    @Inject
    private ClientService clientService;

    public ToggleTextDitheringCommand() {
        super(List.of("toggletextdithering", "ttd"));

        setDescription("Get the player to toggle the text dithering state");
        setUsage("<client>");

        setMinArgs(0);
        setMaxArgs(1);

        addResolver(0, RemoteClient.class);
    }

    @Override
    public CommandResult onExecute(CommandContext context) {
        RemoteClient client;
        if (context.size() > 0) {
            client = context.getAt(0, RemoteClient.class);
        } else {
            client = clientService.getClient("default");
        }
        if (client == null) {
            return CommandResult.INCORRECT_USAGE;
        }
        PlayerConfig config = client.getConfig();
        client.setConfig(config.withTextDithering(!config.isTextDithering()));
        return CommandResult.OK;
    }
}
