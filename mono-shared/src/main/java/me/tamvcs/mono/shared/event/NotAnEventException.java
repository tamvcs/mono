package me.tamvcs.mono.shared.event;

/**
 * @author tamvcs
 */
public class NotAnEventException extends RuntimeException {
    NotAnEventException(String message) {
        super(message);
    }
}
