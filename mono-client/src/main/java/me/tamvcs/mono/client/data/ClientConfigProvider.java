package me.tamvcs.mono.client.data;

import me.tamvcs.mono.shared.data.ConfigProvider;

import java.nio.file.Path;

/**
 * @author tamvcs
 */
public class ClientConfigProvider extends ConfigProvider<ClientConfig> {
    public ClientConfigProvider(Path path) {
        super(path);
    }
}
