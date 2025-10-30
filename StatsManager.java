package com.dt180g.project.stats;

import com.dt180g.project.support.AppConfig;
import com.dt180g.project.support.Randomizer;

import java.util.List;

/**
 * Eager Singleton that exposes canonical stat name collections
 * and helpers to pick random Attribute/Trait names.
 * @author Muntaser Ibrahim
 */
public final class StatsManager {
    /** Singleton instance. */
    public static final StatsManager INSTANCE = new StatsManager();

    private final List<String> attributeNames = List.of(
            AppConfig.ATTRIBUTE_STRENGTH,
            AppConfig.ATTRIBUTE_DEXTERITY,
            AppConfig.ATTRIBUTE_INTELLIGENCE,
            AppConfig.ATTRIBUTE_WILLPOWER
    );

    private final List<String> traitNames = List.of(
            AppConfig.TRAIT_VITALITY,
            AppConfig.TRAIT_ENERGY,
            AppConfig.TRAIT_ATTACK_RATE,
            AppConfig.TRAIT_DEFENSE_RATE
    );

    private final List<String> combatStatNames = List.of(
            AppConfig.COMBAT_STAT_ACTION_POINTS,
            AppConfig.COMBAT_STAT_PHYSICAL_POWER,
            AppConfig.COMBAT_STAT_MAGIC_POWER,
            AppConfig.COMBAT_STAT_HEALING_POWER
    );

    private StatsManager() { }

    /** @return immutable list of attribute names. */
    public List<String> getAttributeNames() { return attributeNames; }

    /** @return immutable list of trait names. */
    public List<String> getTraitNames() { return traitNames; }

    /** @return immutable list of combat stat names. */
    public List<String> getCombatStatNames() { return combatStatNames; }

    /** @return a random attribute name. */
    public String getRandomAttributeName() {
        int idx = Randomizer.INSTANCE.getRandomValue(attributeNames.size() - 1);
        return attributeNames.get(idx);
    }

    /** @return a random trait name. */
    public String getRandomTraitName() {
        int idx = Randomizer.INSTANCE.getRandomValue(traitNames.size() - 1);
        return traitNames.get(idx);
    }

}
