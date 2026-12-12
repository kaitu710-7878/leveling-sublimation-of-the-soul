package dev.modding.sublimation.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SublimationLogicTest {

    @Test
    void testExponentialMultiplier() {
        assertEquals(1.0, SublimationLogic.calculateExpMultiplier(0), 1e-12);
        assertEquals(0.5, SublimationLogic.calculateExpMultiplier(1), 1e-12);
        assertEquals(0.25, SublimationLogic.calculateExpMultiplier(2), 1e-12);
        assertEquals(0.125, SublimationLogic.calculateExpMultiplier(3), 1e-12);
        assertEquals(1.0 / 1024.0, SublimationLogic.calculateExpMultiplier(10), 1e-12);
    }

    @Test
    void testGainedExpCalculation() {
        assertEquals(20.0, SublimationLogic.calculateGainedExp(20.0, 0), 1e-12);
        assertEquals(10.0, SublimationLogic.calculateGainedExp(20.0, 1), 1e-12);
        assertEquals(5.0, SublimationLogic.calculateGainedExp(20.0, 2), 1e-12);
        assertEquals(0.0, SublimationLogic.calculateGainedExp(0.0, 0), 1e-12);
        assertEquals(0.0, SublimationLogic.calculateGainedExp(-10.0, 0), 1e-12);
    }

    @Test
    void testSublimationAndOverflowDiscard() {
        // Below threshold: accumulates normally
        var r1 = SublimationLogic.applyExperienceGain(950.0, 0, 20.0, 1000.0);
        assertFalse(r1.sublimated());
        assertEquals(970.0, r1.newSoulExp(), 1e-12);
        assertEquals(0, r1.newSublimationCount());

        // Exactly 1000: sublimates, resets to 0
        var r2 = SublimationLogic.applyExperienceGain(980.0, 0, 20.0, 1000.0);
        assertTrue(r2.sublimated());
        assertEquals(0.0, r2.newSoulExp(), 1e-12);
        assertEquals(1, r2.newSublimationCount());

        // Overflow (e.g. 980 + 500 = 1480): sublimates once, excess 480 is discarded
        var r3 = SublimationLogic.applyExperienceGain(980.0, 2, 500.0, 1000.0);
        assertTrue(r3.sublimated());
        assertEquals(0.0, r3.newSoulExp(), 1e-12);
        assertEquals(3, r3.newSublimationCount());
    }
}
