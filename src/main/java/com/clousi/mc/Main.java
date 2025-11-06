package com.clousi.mc;

import com.avrix.commands.CommandsManager;
import com.avrix.plugin.Metadata;
import com.avrix.plugin.Plugin;
import com.avrix.utils.YamlFile;

public class Main extends Plugin {
    private static Main instance;

    public Main(Metadata metadata) {
        super(metadata);
    }

    @Override
    public void onInitialize() {
        instance = this;
        loadDefaultConfig();

        CommandsManager.addCommand(new MessageCommand());
    }

    public static Main getInstance() {
        return instance;
    }

    public static YamlFile getConfig() {
        return instance.getDefaultConfig();
    }
}
