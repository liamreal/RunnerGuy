package com.liamreal.components.combat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.liamreal.time.TimeProvider;

class HealthTest {
    private TimeProvider timeProvider;
    private final long DAMAGE_COOLDOWN_NANOS = TimeUnit.MILLISECONDS.toNanos(Health.DAMAGE_COOLDOWN_MILLISECONDS);
    private final long SPAWN_COOLDOWN_NANOS = TimeUnit.MILLISECONDS.toNanos(Health.SPAWN_COOLDOWN_MILLISECONDS);

    @BeforeEach
    void setUp() {
        // will use this interface and mock what it has to return for each test
        timeProvider = mock(TimeProvider.class);
    }

    
    @Test
    void staticHealthAttributesNonNegative() {
        assertTrue(Health.SPAWN_COOLDOWN_MILLISECONDS >= 0);
        assertTrue(Health.DAMAGE_COOLDOWN_MILLISECONDS >= 0);
    }

    @Test
    void constructorSetsHealth() {
        // time provider specified for explicitness but unused in this test
        Health health = new Health(50, 100, timeProvider);

        assertEquals(50, health.getHealth());
    }

    @Test
    void singleArgumentConstructorStartsFullyHealed() {
        Health health = new Health(100, timeProvider);

        assertEquals(100, health.getHealth());
    }

    @Test
    void damageDoesNothingDuringSpawnCooldown() {
        when(timeProvider.nanoTime())
                .thenReturn(
                        0L,  // constructor
                        SPAWN_COOLDOWN_NANOS - 1  // damage() occurs before spawn cooldown ends
                );

        Health health = new Health(100, timeProvider);

        health.damage(25);

        // less than the spawn cooldown has passed
        assertEquals(100, health.getHealth());
    }

    @Test
    void damageDoesNothingDuringDamageCooldown() {
        when(timeProvider.nanoTime())
                .thenReturn(
                        0L,  // constructor
                        0L + SPAWN_COOLDOWN_NANOS,                                                // damage() occurs right as spawn cooldown ends
                        0L - TimeUnit.MILLISECONDS.toNanos(1)   // damage() occurs before damage cooldown ends (at start this is spawn time - 1)
                );

        Health health = new Health(100, timeProvider);

        health.damage(25);

        // spawn cooldown expired, damage cooldown still active
        assertEquals(100, health.getHealth());
    }

    @Test
    void damageReducesHealthAfterBothCooldowns() {
        when(timeProvider.nanoTime())
                .thenReturn(
                        0L,  // constructor
                        0L + SPAWN_COOLDOWN_NANOS,      // damage() after spawn cooldown gone
                        0L + DAMAGE_COOLDOWN_NANOS      // damage() after damage cooldown
                );

        Health health = new Health(100, timeProvider);

        health.damage(25);

        assertEquals(75, health.getHealth());
    }

    @Test
    void damageCannotReduceHealthBelowZero() {
        when(timeProvider.nanoTime())
                .thenReturn(
                        0L,  // constructor
                        0L + SPAWN_COOLDOWN_NANOS,      // damage()
                        0L + DAMAGE_COOLDOWN_NANOS      // damage() after damage cooldown
                );

        Health health = new Health(50, timeProvider);

        health.damage(100);

        assertEquals(0, health.getHealth());
    }

    @Test
    void secondDamageDuringDamageCooldownIsIgnored() {
        when(timeProvider.nanoTime())
                .thenReturn(
                        0L,  // constructor
                        0L + SPAWN_COOLDOWN_NANOS,  // first damage()
                        0L + DAMAGE_COOLDOWN_NANOS, // first damage() not during damage cooldown
                        0L, // updateLastDamageTime
                        0L + SPAWN_COOLDOWN_NANOS,  // second damage(), still after spawn cooldown
                        0L + DAMAGE_COOLDOWN_NANOS - TimeUnit.MILLISECONDS.toNanos(1)
                );

        Health health = new Health(100, timeProvider);

        health.damage(25);
        health.damage(25);

        assertEquals(75, health.getHealth());
    }

    @Test
    void damageCanBeAppliedAfterDamageCooldown() {
        when(timeProvider.nanoTime())
                .thenReturn(
                        0L,  // constructor
                        0L + SPAWN_COOLDOWN_NANOS,  // first damage()
                        0L + DAMAGE_COOLDOWN_NANOS, // first damage()
                        0L, // updateLastDamageTime()
                        0L + SPAWN_COOLDOWN_NANOS,  // second damage()
                        0L + DAMAGE_COOLDOWN_NANOS, // second damage()
                        0L // updateLastDamageTime()

                );

        Health health = new Health(100, timeProvider);

        health.damage(25);
        health.damage(25);

        assertEquals(50, health.getHealth());
    }

    @Test
    void healIncreasesHealth() {
        Health health = new Health(50, 100, timeProvider);

        health.heal(25);

        assertEquals(75, health.getHealth());
    }

    @Test
    void healWillNotExceedMaxHealth() {
        when(timeProvider.nanoTime()).thenReturn(0L);
        when(timeProvider.nanoTime()).thenReturn(0L);

        Health health = new Health(50, 100, timeProvider);

        health.heal(100);

        assertEquals(100, health.getHealth());
    }
}