package net.mehvahdjukaar.suppsquared.fabric;

import net.fabricmc.api.ModInitializer;
import net.mehvahdjukaar.supplementaries.configs.CommonConfigs;
import net.mehvahdjukaar.suppsquared.SuppSquared;

public class SuppSquaredFabric implements ModInitializer {

    @Override
    public void onInitialize() {

        //be sure supp configs are loaded. might cause issues with quilt if i dont for some reason
        CommonConfigs.init();
        SuppSquared.commonInit();

    }

}
