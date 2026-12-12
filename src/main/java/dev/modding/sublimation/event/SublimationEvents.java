package dev.modding.sublimation.event;

import com.mojang.brigadier.Command;
import dev.modding.sublimation.SublimationOfTheSoulMod;
import dev.modding.sublimation.config.SublimationConfig;
import dev.modding.sublimation.logic.SublimationBuffHandler;
import dev.modding.sublimation.logic.SublimationLogic;
import dev.modding.sublimation.registry.ModAttributes;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Event-driven handlers for Soul Experience gain, Sublimation triggers, and attribute synchronization.
 */
@Mod.EventBusSubscriber(modid = SublimationOfTheSoulMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class SublimationEvents {
    private SublimationEvents() {
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        LivingEntity killed = event.getEntity();
        if (killed.level().isClientSide()) {
            return;
        }
        if (!(event.getSource().getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (killed == player || killed instanceof Player) {
            return;
        }
        if (SublimationConfig.COMMON.onlyHostileMobs.get() && !(killed instanceof Enemy)) {
            return;
        }

        AttributeInstance soulExpAttr = player.getAttribute(ModAttributes.SOUL_EXP.get());
        AttributeInstance sublimationAttr = player.getAttribute(ModAttributes.SUBLIMATION_COUNT.get());
        if (soulExpAttr == null || sublimationAttr == null) {
            return;
        }

        int currentCount = Math.max(0, (int) Math.floor(sublimationAttr.getValue()));
        double gainedExp = SublimationLogic.calculateGainedExp(killed.getMaxHealth(), currentCount);
        if (gainedExp <= 0.0) {
            return;
        }

        double threshold = SublimationConfig.COMMON.sublimationThreshold.get();
        SublimationLogic.ProgressionResult result = SublimationLogic.applyExperienceGain(
                soulExpAttr.getBaseValue(),
                (int) Math.floor(sublimationAttr.getBaseValue()),
                gainedExp,
                threshold
        );

        soulExpAttr.setBaseValue(result.newSoulExp());

        if (result.sublimated()) {
            sublimationAttr.setBaseValue(result.newSublimationCount());
            SublimationBuffHandler.applyModifiers(player);

            if (SublimationConfig.COMMON.notifyOnSublimation.get()) {
                player.displayClientMessage(
                        Component.translatable("message." + SublimationOfTheSoulMod.MOD_ID + ".sublimated",
                                result.newSublimationCount()),
                        true
                );
                player.level().playSound(
                        null,
                        player.getX(),
                        player.getY(),
                        player.getZ(),
                        SoundEvents.PLAYER_LEVELUP,
                        SoundSource.PLAYERS,
                        0.75F,
                        1.2F
                );
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (!event.getEntity().level().isClientSide()) {
            SublimationBuffHandler.applyModifiers(event.getEntity());
        }
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        if (event.getEntity().level().isClientSide()) {
            return;
        }
        if (event.isWasDeath() && !SublimationConfig.COMMON.keepProgressOnDeath.get()) {
            return;
        }

        copyAttributeBaseValue(event.getOriginal(), event.getEntity(), ModAttributes.SOUL_EXP.get());
        copyAttributeBaseValue(event.getOriginal(), event.getEntity(), ModAttributes.SUBLIMATION_COUNT.get());
        SublimationBuffHandler.applyModifiers(event.getEntity());
    }

    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (!event.getEntity().level().isClientSide()) {
            SublimationBuffHandler.applyModifiers(event.getEntity());
        }
    }

    @SubscribeEvent
    public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (!event.getEntity().level().isClientSide()) {
            SublimationBuffHandler.applyModifiers(event.getEntity());
        }
    }

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("sublimation")
                        .then(Commands.literal("status")
                                .executes(ctx -> {
                                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                                    AttributeInstance soulExpAttr = player.getAttribute(ModAttributes.SOUL_EXP.get());
                                    AttributeInstance countAttr = player.getAttribute(ModAttributes.SUBLIMATION_COUNT.get());

                                    double exp = soulExpAttr != null ? soulExpAttr.getValue() : 0.0;
                                    int count = countAttr != null ? Math.max(0, (int) Math.floor(countAttr.getValue())) : 0;
                                    double threshold = SublimationConfig.COMMON.sublimationThreshold.get();
                                    double multiplier = SublimationLogic.calculateExpMultiplier(count);

                                    ctx.getSource().sendSuccess(() -> Component.translatable(
                                            "command." + SublimationOfTheSoulMod.MOD_ID + ".status",
                                            count,
                                            String.format("%.2f", exp),
                                            String.format("%.0f", threshold),
                                            String.format("%.6f", multiplier)
                                    ), false);
                                    return Command.SINGLE_SUCCESS;
                                }))
        );
    }

    private static void copyAttributeBaseValue(Player from, Player to, Attribute attribute) {
        AttributeInstance oldInstance = from.getAttribute(attribute);
        AttributeInstance newInstance = to.getAttribute(attribute);
        if (oldInstance != null && newInstance != null) {
            newInstance.setBaseValue(oldInstance.getBaseValue());
        }
    }
}
