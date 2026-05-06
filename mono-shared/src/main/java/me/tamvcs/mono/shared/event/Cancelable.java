package me.tamvcs.mono.shared.event;

/**
 * Interface for marking events as cancelable.
 *
 * @see Event
 * @author tamvcs
 */
public interface Cancelable {

    void setCanceled(boolean canceled);
    boolean isCanceled();

}
