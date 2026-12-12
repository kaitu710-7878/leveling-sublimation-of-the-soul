package dev.modding.sublimation.registry;

import dev.modding.sublimation.SublimationOfTheSoulMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Registers custom player attributes for Soul Experience and Sublimation Count.
 */
@Mod.EventBusSubscriber(modid = SublimationOfTheSoulMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(ForgeRegistries.ATTRIBUTES, SublimationOfTheSoulMod.MOD_ID);

    public static final RegistryObject<Attribute> SOUL_EXP = ATTRIBUTES.register("soul_exp",
            () -> new RangedAttribute(
                    "attribute.name." + SublimationOfTheSoulMod.MOD_ID + ".soul_exp",
                    0.0,
                    0.0,
                    Double.MAX_VALUE
            ).setSyncable(true));

    public static final RegistryObject<Attribute> SUBLIMATION_COUNT = ATTRIBUTES.register("sublimation_count",
            () -> new RangedAttribute(
                    "attribute.name." + SublimationOfTheSoulMod.MOD_ID + ".sublimation_count",
                    0.0,
                    0.0,
                    Double.MAX_VALUE
            ).setSyncable(true));

    private ModAttributes() {
    }

    public static void register(IEventBus modEventBus) {
        ATTRIBUTES.register(modEventBus);
    }

    @SubscribeEvent
    public static void onEntityAttributeModification(EntityAttributeModificationEvent event) {
        if (!event.has(EntityType.PLAYER, SOUL_EXP.get())) {
            event.add(EntityType.PLAYER, SOUL_EXP.get());
        }
        if (!event.has(EntityType.PLAYER, SUBLIMATION_COUNT.get())) {
            event.add(EntityType.PLAYER, SUBLIMATION_COUNT.get());
        }
    }
}
