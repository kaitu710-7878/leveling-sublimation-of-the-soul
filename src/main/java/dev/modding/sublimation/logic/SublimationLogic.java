package dev.modding.sublimation.logic;

/**
 * Pure mathematical and progression logic for Soul Experience and Sublimation.
 */
public final class SublimationLogic {
    private SublimationLogic() {
    }

    /**
     * Calculates the experience multiplier: 1 / 2^sublimationCount.
     */
    public static double calculateExpMultiplier(int sublimationCount) {
        if (sublimationCount <= 0) {
            return 1.0;
        }
        return Math.pow(0.5, sublimationCount);
    }

    /**
     * Calculates gained Soul Experience from an enemy's max health and current sublimation count.
     */
    public static double calculateGainedExp(double enemyMaxHealth, int sublimationCount) {
        if (enemyMaxHealth <= 0.0) {
            return 0.0;
        }
        return enemyMaxHealth * calculateExpMultiplier(sublimationCount);
    }

    /**
     * Applies gained Soul Experience and triggers Sublimation if the threshold is reached.
     * Any overflow experience beyond the threshold is discarded (Soul Experience resets to 0).
     */
    public static ProgressionResult applyExperienceGain(
            double currentExp,
            int currentSublimationCount,
            double gainedExp,
            double threshold
    ) {
        double safeExp = Math.max(0.0, currentExp);
        int safeCount = Math.max(0, currentSublimationCount);
        if (gainedExp <= 0.0 || threshold <= 0.0) {
            return new ProgressionResult(safeExp, safeCount, false);
        }

        double totalExp = safeExp + gainedExp;
        if (totalExp >= threshold) {
            return new ProgressionResult(0.0, safeCount + 1, true);
        }
        return new ProgressionResult(totalExp, safeCount, false);
    }

    public record ProgressionResult(double newSoulExp, int newSublimationCount, boolean sublimated) {
    }
}
