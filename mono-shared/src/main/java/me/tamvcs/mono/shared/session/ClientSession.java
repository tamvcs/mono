package me.tamvcs.mono.shared.session;

import lombok.EqualsAndHashCode;
import lombok.Value;

import java.util.UUID;

/**
 * @author tamvcs
 */
@Value
public class ClientSession {
    @EqualsAndHashCode.Exclude String name;
    UUID uniqueId;
}
