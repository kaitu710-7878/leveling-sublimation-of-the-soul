package dev.modding.sublimation.config;

import net.minecraftforge.common.ForgeConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

/**
 * Common configuration for Leveling - Sublimation of the Soul.
 */
public final class SublimationConfig {
    public static final ForgeConfigSpec SPEC;
    public static final Common COMMON;

    static {
        Pair<Common, ForgeConfigSpec> specPair = new ForgeConfigSpec.Builder().configure(Common::new);
        SPEC = specPair.getRight();
        COMMON = specPair.getLeft();
    }

    private SublimationConfig() {
    }

    public static final class Common {
        public final ForgeConfigSpec.DoubleValue sublimationThreshold;
        public final ForgeConfigSpec.BooleanValue onlyHostileMobs;
        public final ForgeConfigSpec.BooleanValue notifyOnSublimation;
        public final ForgeConfigSpec.BooleanValue keepProgressOnDeath;

        public final ForgeConfigSpec.DoubleValue maxHealthFlatPerSublimation;
        public final ForgeConfigSpec.DoubleValue maxHealthPercentPerSublimation;
        public final ForgeConfigSpec.DoubleValue armorFlatPerSublimation;
        public final ForgeConfigSpec.DoubleValue armorPercentPerSublimation;
        public final ForgeConfigSpec.DoubleValue armorToughnessFlatPerSublimation;
        public final ForgeConfigSpec.DoubleValue armorToughnessPercentPerSublimation;
        public final ForgeConfigSpec.DoubleValue attackDamageFlatPerSublimation;
        public final ForgeConfigSpec.DoubleValue attackDamagePercentPerSublimation;

        Common(ForgeConfigSpec.Builder builder) {
            builder.push("progression");

            sublimationThreshold = builder
                    .comment("Soul Experience required to trigger one Sublimation (excess EXP is discarded).")
                    .defineInRange("sublimationThreshold", 1000.0, 1.0, Double.MAX_VALUE);

            onlyHostileMobs = builder
                    .comment("If true, only hostile mobs (implementing Enemy) grant Soul Experience.")
                    .define("onlyHostileMobs", false);

            notifyOnSublimation = builder
                    .comment("If true, display an action bar message and play a sound when Sublimation occurs.")
                    .define("notifyOnSublimation", true);

            keepProgressOnDeath = builder
                    .comment("If true, Soul Experience and Sublimation Count are preserved across death.")
                    .define("keepProgressOnDeath", true);

            builder.pop();
            builder.push("modifiers");

            maxHealthFlatPerSublimation = builder
                    .comment("Flat Max Health bonus per Sublimation.")
                    .defineInRange("maxHealthFlatPerSublimation", 4.0, 0.0, 100000.0);

            maxHealthPercentPerSublimation = builder
                    .comment("Percentage Max Health bonus (MULTIPLY_BASE) per Sublimation (0.05 = +5%).")
                    .defineInRange("maxHealthPercentPerSublimation", 0.05, 0.0, 1000.0);

            armorFlatPerSublimation = builder
                    .comment("Flat Armor bonus per Sublimation.")
                    .defineInRange("armorFlatPerSublimation", 2.0, 0.0, 100000.0);

            armorPercentPerSublimation = builder
                    .comment("Percentage Armor bonus (MULTIPLY_BASE) per Sublimation (0.05 = +5%).")
                    .defineInRange("armorPercentPerSublimation", 0.05, 0.0, 1000.0);

            armorToughnessFlatPerSublimation = builder
                    .comment("Flat Armor Toughness bonus per Sublimation.")
                    .defineInRange("armorToughnessFlatPerSublimation", 1.0, 0.0, 100000.0);

            armorToughnessPercentPerSublimation = builder
                    .comment("Percentage Armor Toughness bonus (MULTIPLY_BASE) per Sublimation (0.025 = +2.5%).")
                    .defineInRange("armorToughnessPercentPerSublimation", 0.025, 0.0, 1000.0);

            attackDamageFlatPerSublimation = builder
                    .comment("Flat Attack Damage bonus per Sublimation.")
                    .defineInRange("attackDamageFlatPerSublimation", 0.5, 0.0, 100000.0);

            attackDamagePercentPerSublimation = builder
                    .comment("Percentage Attack Damage bonus (MULTIPLY_BASE) per Sublimation (0.04 = +4%).")
                    .defineInRange("attackDamagePercentPerSublimation", 0.04, 0.0, 1000.0);

            builder.pop();
        }
    }
}
