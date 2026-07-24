package com.mars.worldwonders;

import com.mars.deimos.config.DeimosConfig;

public class CommonClass {
    public static void init() {
        DeimosConfig.init(Constants.MOD_ID, WorldWondersConfig.class);
    }
}
