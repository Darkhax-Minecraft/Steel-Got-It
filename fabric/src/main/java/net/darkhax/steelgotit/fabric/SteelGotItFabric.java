package net.darkhax.steelgotit.fabric;

import net.darkhax.steelgotit.common.impl.SteelGotIt;
import net.fabricmc.api.ModInitializer;

public class SteelGotItFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        SteelGotIt.init();
    }
}