package me.tamvcs.mono.shared.event;

/**
 * @author tamvcs
 */
public class EventDispatchFailedException extends RuntimeException {
    EventDispatchFailedException(String message) {
        super(message);
    }

    EventDispatchFailedException(String message, Throwable cause) {
        super(message, cause);
    }
}
