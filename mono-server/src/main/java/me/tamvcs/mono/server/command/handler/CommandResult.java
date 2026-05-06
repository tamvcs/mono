package me.tamvcs.mono.server.command.handler;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author tamvcs
 */
@Getter
@AllArgsConstructor
public enum CommandResult {
    OK(true),
    INCORRECT_USAGE(false),
    SILENT_FAIL(false);

    private final boolean success;
}


