package com.mars.worldwonders;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class WorldWonders {
    public WorldWonders(IEventBus eventBus) {
        CommonClass.init();
    }
}
