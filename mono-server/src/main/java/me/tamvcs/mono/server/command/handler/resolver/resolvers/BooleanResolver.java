package me.tamvcs.mono.server.command.handler.resolver.resolvers;

import me.tamvcs.mono.server.command.handler.CommandContext;
import me.tamvcs.mono.server.command.handler.CommandResult;
import me.tamvcs.mono.server.command.handler.resolver.ArgumentResolver;
import me.tamvcs.mono.server.command.handler.resolver.UnresolvedException;

/**
 * @author tamvcs
 */
public class BooleanResolver implements ArgumentResolver<Boolean> {
    @Override
    public Boolean resolve(CommandContext context, String arg) {
        if (arg.equalsIgnoreCase("false")) {
            return false;
        } else if (arg.equalsIgnoreCase("true")) {
            return true;
        }
        throw new UnresolvedException();
    }

    @Override
    public CommandResult failed(CommandContext context) {
        return CommandResult.INCORRECT_USAGE;
    }
}
