package me.tamvcs.mono.shared.packet;

import me.tamvcs.mono.shared.store.Store;

/**
 * @author tamvcs
 */
public abstract class PacketStore extends Store<Integer, Class<? extends Packet<? extends PacketHandler>>> {

}
