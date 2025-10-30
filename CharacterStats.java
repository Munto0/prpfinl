package com.dt180g.project.characters;

import com.dt180g.project.stats.*;
import com.dt180g.project.support.AppConfig;
import com.dt180g.project.support.IOHelper;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Holds and manages all character stats
 * @author Muntaser Ibrahim.
 */
public class CharacterStats {
    private final Map<String, BaseStat> stats = new LinkedHashMap<>();

    /**
     * Construct and register all stats.
     * @param attributeValues order: Strength, Dexterity, Intelligence, Willpower
     */
    public CharacterStats(final List<Integer> attributeValues) {
        // Attributes (spec: value scaled by ATTRIBUTE_BASE_VALUE)
        Attribute str = new Attribute(AppConfig.ATTRIBUTE_STRENGTH,
                attributeValues.get(0) * AppConfig.ATTRIBUTE_BASE_VALUE);
        Attribute dex = new Attribute(AppConfig.ATTRIBUTE_DEXTERITY,
                attributeValues.get(1) * AppConfig.ATTRIBUTE_BASE_VALUE);
        Attribute intel = new Attribute(AppConfig.ATTRIBUTE_INTELLIGENCE,
                attributeValues.get(2) * AppConfig.ATTRIBUTE_BASE_VALUE);
        Attribute will = new Attribute(AppConfig.ATTRIBUTE_WILLPOWER,
                attributeValues.get(3) * AppConfig.ATTRIBUTE_BASE_VALUE);

        stats.put(str.getStatName(), str);
        stats.put(dex.getStatName(), dex);
        stats.put(intel.getStatName(), intel);
        stats.put(will.getStatName(), will);

        // Traits
        Trait vitality = new Trait(AppConfig.TRAIT_VITALITY, AppConfig.TRAIT_VITALITY_BASE_VALUE);
        Trait energy = new Trait(AppConfig.TRAIT_ENERGY, AppConfig.TRAIT_ENERGY_BASE_VALUE);
        Trait attackRate = new Trait(AppConfig.TRAIT_ATTACK_RATE, AppConfig.TRAIT_ATTACK_RATE_BASE_VALUE);
        Trait defenseRate = new Trait(AppConfig.TRAIT_DEFENSE_RATE, AppConfig.TRAIT_DEFENCE_RATE_BASE_VALUE);

        stats.put(vitality.getStatName(), vitality);
        stats.put(energy.getStatName(), energy);
        stats.put(attackRate.getStatName(), attackRate);
        stats.put(defenseRate.getStatName(), defenseRate);

        // Combat Stats
        CombatStat actionPoints = new CombatStat(AppConfig.COMBAT_STAT_ACTION_POINTS, dex, attackRate);
        CombatStat physicalPower = new CombatStat(AppConfig.COMBAT_STAT_PHYSICAL_POWER, str, attackRate);
        CombatStat magicalPower = new CombatStat(AppConfig.COMBAT_STAT_MAGIC_POWER, intel, attackRate);
        CombatStat healingPower = new CombatStat(AppConfig.COMBAT_STAT_HEALING_POWER, will, attackRate);

        stats.put(actionPoints.getStatName(), actionPoints);
        stats.put(physicalPower.getStatName(), physicalPower);
        stats.put(magicalPower.getStatName(), magicalPower);
        stats.put(healingPower.getStatName(), healingPower);
    }

    /** @return underlying map of all stats by name. */
    public Map<String, BaseStat> getAll() { return stats; }

    /** Get a stat by its display name. */
    public BaseStat getStat(final String name) { return stats.get(name); }

    /*  Values by name */

    /** @return modified value for named stat. */
    public int getStatValue(final String name) {
        return getStat(name).getModifiedValue();
    }

    /** @return Physical Power modified value. */
    public int getPhysicalPower() { return getStatValue(AppConfig.COMBAT_STAT_PHYSICAL_POWER); }

    /** @return Magical Power modified value. */
    public int getMagicPower() { return getStatValue(AppConfig.COMBAT_STAT_MAGIC_POWER); }

    /** @return Healing Power modified value. */
    public int getHealingPower() { return getStatValue(AppConfig.COMBAT_STAT_HEALING_POWER); }

    /** British spelling in test; returns "Defense Rate". */
    public int getDefenceRate() { return getStatValue(AppConfig.TRAIT_DEFENSE_RATE); }

    /** @return Attack Rate modified value. */
    public int getAttackRate() { return getStatValue(AppConfig.TRAIT_ATTACK_RATE); }

    /*  Pools */

    /** @return base + static (total max) HP. */
    public int getTotalHitPoints() {
        BaseStat s = getStat(AppConfig.TRAIT_VITALITY);
        return s.getBaseValue() + s.getStaticModifier();
    }

    /** @return current HP (includes dynamic). */
    public int getCurrentHitPoints() { return getHitPoints(); }

    /** Shortcut used elsewhere. */
    public int getHitPoints() { return getStat(AppConfig.TRAIT_VITALITY).getModifiedValue(); }

    /** Reset current HP to total (zero dynamic). */
    public void resetHitPoints() {
        getStat(AppConfig.TRAIT_VITALITY).resetDynamicModifier();
    }

    /*  Pools*/

    /** @return base + static (total max) AP. */
    public int getTotalActionPoints() {
        BaseStat s = getStat(AppConfig.COMBAT_STAT_ACTION_POINTS);
        return s.getBaseValue() + s.getStaticModifier();
    }

    /** @return current AP (includes dynamic). */
    public int getCurrentActionPoints() { return getActionPoints(); }

    /** Shortcut used elsewhere. */
    public int getActionPoints() { return getStat(AppConfig.COMBAT_STAT_ACTION_POINTS).getModifiedValue(); }

    /** Reset current AP to total (zero dynamic). */
    public void resetActionPoints() {
        getStat(AppConfig.COMBAT_STAT_ACTION_POINTS).resetDynamicModifier();
    }

    /* Pools */

    /** @return base + static (total max) Energy. */
    public int getTotalEnergyLevel() {
        BaseStat s = getStat(AppConfig.TRAIT_ENERGY);
        return s.getBaseValue() + s.getStaticModifier();
    }

    /** @return current Energy (includes dynamic). */
    public int getCurrentEnergyLevel() { return getEnergy(); }

    /** Shortcut used elsewhere. */
    public int getEnergy() { return getStat(AppConfig.TRAIT_ENERGY).getModifiedValue(); }

    /** Adjust Energy dynamic modifier (positive restore / negative spend). */
    public void adjustEnergyLevel(final int amount) {
        getStat(AppConfig.TRAIT_ENERGY).adjustDynamicModifier(amount);
    }

    /** Reset current Energy to total (zero dynamic). */
    public void resetEnergyLevel() {
        getStat(AppConfig.TRAIT_ENERGY).resetDynamicModifier();
    }

    /*  Convenience adjusters  */

    /** Adjust AP dynamic modifier. Positive to add AP; negative to spend. */
    public void adjustActionPoints(final int amount) {
        getStat(AppConfig.COMBAT_STAT_ACTION_POINTS).adjustDynamicModifier(amount);
    }

    /** Adjust HP dynamic modifier. Negative to take damage; positive to heal. */
    public void adjustHitPoints(final int amount) {
        getStat(AppConfig.TRAIT_VITALITY).adjustDynamicModifier(amount);
    }

    /** Adjust Energy dynamic modifier. Positive to restore; negative to spend. */
    public void adjustEnergy(final int amount) {
        adjustEnergyLevel(amount);
    }

    /* Generic adjusters  */

    /** Adjust stat's dynamic modifier. */
    public void adjustDynamic(final String statName, final int amount) {
        getStat(statName).adjustDynamicModifier(amount);
    }

    /** Adjust stat's static modifier. */
    public void adjustStatic(final String statName, final int amount) {
        getStat(statName).adjustStaticModifier(amount);
    }

    /**
     * Human-readable table of all stats using {@link IOHelper#formatAsTable(List)}.
     */
    @Override
    public String toString() {
        List<List<String>> rows = new ArrayList<>();
        for (BaseStat s : stats.values()) {
            String[] parts = s.toString().split(" \\| ");
            rows.add(List.of(parts[0], parts[1], parts[2]));
        }
        return IOHelper.formatAsTable(rows);
    }
}
