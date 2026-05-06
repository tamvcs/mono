package me.tamvcs.mono.server.command.server;

import lombok.AllArgsConstructor;
import me.tamvcs.jeorge.Injector;
import me.tamvcs.mono.server.command.commands.ServerHelpCommand;
import me.tamvcs.mono.server.command.commands.ShutdownCommand;
import me.tamvcs.mono.server.command.commands.clients.ClientInfoCommand;
import me.tamvcs.mono.server.command.commands.clients.ClientsCommand;
import me.tamvcs.mono.server.command.commands.player.NowPlayingCommand;
import me.tamvcs.mono.server.command.commands.player.PauseCommand;
import me.tamvcs.mono.server.command.commands.player.PlayCommand;
import me.tamvcs.mono.server.command.commands.player.SkipCommand;
import me.tamvcs.mono.server.command.commands.player.queue.QueueCommand;
import me.tamvcs.mono.server.command.commands.player.toggle.ToggleColorCommand;
import me.tamvcs.mono.server.command.commands.player.toggle.ToggleTextDitheringCommand;
import me.tamvcs.mono.server.command.commands.player.toggle.ToggleTrueColorCommand;
import me.tamvcs.mono.server.command.handler.BaseCommand;
import me.tamvcs.mono.server.command.handler.CommandHandler;

import java.util.List;

/**
 * @author tamvcs
 */
@AllArgsConstructor
public class CommandInitializer {
    private static final List<Class<? extends BaseCommand>> commandTypes = List.of(
            ServerHelpCommand.class,
            PauseCommand.class,
            PlayCommand.class,
            SkipCommand.class,
            ClientInfoCommand.class,
            ClientsCommand.class,
            NowPlayingCommand.class,
            QueueCommand.class,
            ShutdownCommand.class,
            ToggleColorCommand.class,
            ToggleTrueColorCommand.class,
            ToggleTextDitheringCommand.class
    );

    private final Injector injector;
    private final CommandHandler commandHandler;

    public void initialize() {
        commandTypes.stream().map(injector::createInstance).forEach(commandHandler::register);
    }
}
