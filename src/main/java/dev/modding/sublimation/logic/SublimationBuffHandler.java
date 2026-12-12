package dev.modding.sublimation.logic;

import dev.modding.sublimation.config.SublimationConfig;
import dev.modding.sublimation.registry.ModAttributes;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

import java.util.UUID;

/**
 * Applies and updates event-driven AttributeModifiers based on the player's Sublimation Count.
 */
public final class SublimationBuffHandler {
    private static final UUID MAX_HEALTH_FLAT_UUID = UUID.fromString("b8d8e61e-293c-4f2d-9f0a-7c1b5f8e1a01");
    private static final UUID MAX_HEALTH_PCT_UUID = UUID.fromString("b8d8e61e-293c-4f2d-9f0a-7c1b5f8e1a02");
    private static final UUID ARMOR_FLAT_UUID = UUID.fromString("b8d8e61e-293c-4f2d-9f0a-7c1b5f8e1a03");
    private static final UUID ARMOR_PCT_UUID = UUID.fromString("b8d8e61e-293c-4f2d-9f0a-7c1b5f8e1a04");
    private static final UUID TOUGHNESS_FLAT_UUID = UUID.fromString("b8d8e61e-293c-4f2d-9f0a-7c1b5f8e1a05");
    private static final UUID TOUGHNESS_PCT_UUID = UUID.fromString("b8d8e61e-293c-4f2d-9f0a-7c1b5f8e1a06");
    private static final UUID ATTACK_FLAT_UUID = UUID.fromString("b8d8e61e-293c-4f2d-9f0a-7c1b5f8e1a07");
    private static final UUID ATTACK_PCT_UUID = UUID.fromString("b8d8e61e-293c-4f2d-9f0a-7c1b5f8e1a08");

    private SublimationBuffHandler() {
    }

    /**
     * Synchronizes all sublimation attribute modifiers on the given player.
     * Intended to be called only on discrete events (sublimation, login, respawn, dimension change).
     */
    public static void applyModifiers(Player player) {
        AttributeInstance countAttr = player.getAttribute(ModAttributes.SUBLIMATION_COUNT.get());
        int count = countAttr != null ? Math.max(0, (int) Math.floor(countAttr.getValue())) : 0;

        SublimationConfig.Common cfg = SublimationConfig.COMMON;

        updateModifierPair(
                player,
                Attributes.MAX_HEALTH,
                MAX_HEALTH_FLAT_UUID,
                "Sublimation Max Health Flat",
                cfg.maxHealthFlatPerSublimation.get() * count,
                MAX_HEALTH_PCT_UUID,
                "Sublimation Max Health Percent",
                cfg.maxHealthPercentPerSublimation.get() * count
        );

        updateModifierPair(
                player,
                Attributes.ARMOR,
                ARMOR_FLAT_UUID,
                "Sublimation Armor Flat",
                cfg.armorFlatPerSublimation.get() * count,
                ARMOR_PCT_UUID,
                "Sublimation Armor Percent",
                cfg.armorPercentPerSublimation.get() * count
        );

        updateModifierPair(
                player,
                Attributes.ARMOR_TOUGHNESS,
                TOUGHNESS_FLAT_UUID,
                "Sublimation Armor Toughness Flat",
                cfg.armorToughnessFlatPerSublimation.get() * count,
                TOUGHNESS_PCT_UUID,
                "Sublimation Armor Toughness Percent",
                cfg.armorToughnessPercentPerSublimation.get() * count
        );

        updateModifierPair(
                player,
                Attributes.ATTACK_DAMAGE,
                ATTACK_FLAT_UUID,
                "Sublimation Attack Damage Flat",
                cfg.attackDamageFlatPerSublimation.get() * count,
                ATTACK_PCT_UUID,
                "Sublimation Attack Damage Percent",
                cfg.attackDamagePercentPerSublimation.get() * count
        );

        if (player.getHealth() > player.getMaxHealth()) {
            player.setHealth(player.getMaxHealth());
        }
    }

    private static void updateModifierPair(
            Player player,
            Attribute targetAttribute,
            UUID flatUuid,
            String flatName,
            double flatValue,
            UUID pctUuid,
            String pctName,
            double pctValue
    ) {
        AttributeInstance instance = player.getAttribute(targetAttribute);
        if (instance == null) {
            return;
        }

        instance.removeModifier(flatUuid);
        instance.removeModifier(pctUuid);

        if (flatValue > 0.0) {
            instance.addPermanentModifier(new AttributeModifier(
                    flatUuid, flatName, flatValue, AttributeModifier.Operation.ADDITION
            ));
        }
        if (pctValue > 0.0) {
            instance.addPermanentModifier(new AttributeModifier(
                    pctUuid, pctName, pctValue, AttributeModifier.Operation.MULTIPLY_BASE
            ));
        }
    }
}
