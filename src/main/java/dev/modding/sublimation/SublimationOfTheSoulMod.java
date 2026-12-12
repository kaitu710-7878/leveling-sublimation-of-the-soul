package dev.modding.sublimation;

import dev.modding.sublimation.config.SublimationConfig;
import dev.modding.sublimation.registry.ModAttributes;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/**
 * Main entry point for Leveling - Sublimation of the Soul.
 */
@Mod(SublimationOfTheSoulMod.MOD_ID)
public class SublimationOfTheSoulMod {
    public static final String MOD_ID = "sublimation_of_the_soul";

    public SublimationOfTheSoulMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModAttributes.register(modEventBus);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SublimationConfig.SPEC);
    }
}
