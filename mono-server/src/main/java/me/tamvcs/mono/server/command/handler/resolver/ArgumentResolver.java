package me.tamvcs.mono.server.command.handler.resolver;

import me.tamvcs.mono.server.command.handler.CommandContext;
import me.tamvcs.mono.server.command.handler.CommandResult;

/**
 * @author tamvcs
 */
public interface ArgumentResolver<T> {
    T resolve(CommandContext context, String arg);

    CommandResult failed(CommandContext context);
}
