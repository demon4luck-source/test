package dev.fernandfable;

import dev.fernandfable.registry.FFBlocks;
import dev.fernandfable.registry.FFItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(FernAndFable.MOD_ID)
public final class FernAndFable {
    public static final String MOD_ID = "fernandfable";
    public FernAndFable(IEventBus bus) {
        FFBlocks.register(bus);
        FFItems.register(bus);
    }
}
