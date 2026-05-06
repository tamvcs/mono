package me.tamvcs.mono.server.data;

import me.tamvcs.mono.shared.data.ConfigProvider;

import java.nio.file.Path;

/**
 * @author tamvcs
 */
public class ServerConfigProvider extends ConfigProvider<ServerConfig> {
    public ServerConfigProvider(Path path) {
        super(path);
    }
}
