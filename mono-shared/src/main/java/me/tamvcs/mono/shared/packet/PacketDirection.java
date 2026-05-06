package me.tamvcs.mono.shared.packet;

/**
 * An enum that represents the direction a packet is travelling.
 * @author tamvcs
 */
public enum PacketDirection {

    /**
     * Represents packets being sent from the client to the server.
     */
    SERVERBOUND,

    /**
     * Represents packets being sent from the server to the client.
     */
    CLIENTBOUND
}
