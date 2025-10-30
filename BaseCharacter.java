package com.dt180g.project.characters;

import com.dt180g.project.GameEngine;
import com.dt180g.project.abilities.AbilityInfo;
import com.dt180g.project.abilities.BaseAbility;
import com.dt180g.project.support.ActivityLogger;
import com.dt180g.project.support.AppConfig;
import com.dt180g.project.support.Randomizer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Core character type holding stats, equipment and abilities.
 * Concrete heroes/enemies extend this and implement {@link #doTurn()}.
 * @author Muntaser Ibrahim
 */
public abstract class BaseCharacter {
    private final String name;
    private final boolean isHero;

    private final CharacterStats characterStats;
    private final CharacterEquipment equipment;
    private final List<BaseAbility> abilities = new ArrayList<>();

    /**
     * @param name character display name
     * @param isHero true for heroes, false for enemies
     * @param stats composed {@link CharacterStats}
     * @param equipment composed {@link CharacterEquipment}
     */
    protected BaseCharacter(final String name, final boolean isHero,
                            final CharacterStats stats, final CharacterEquipment equipment) {
        this.name = name;
        this.isHero = isHero;
        this.characterStats = stats;
        this.equipment = equipment;
    }

    /*  identity & state  */

    /** @return character name. */
    public String getCharacterName() { return name; }

    /** @return current HP. */
    public int getHitPoints() { return characterStats.getHitPoints(); }

    /** @return current AP (Action Points). */
    public int getActionPoints() { return characterStats.getActionPoints(); }

    /** @return current Energy. */
    public int getEnergy() { return characterStats.getEnergy(); }

    /** @return true if HP &lt; 1. */
    public boolean isDead() { return getHitPoints() < 1; }

    /** @return underlying stats. */
    public CharacterStats getCharacterStats() { return characterStats; }

    /** @return equipped items container. */
    public CharacterEquipment getCharacterEquipment() { return equipment; }

    /** Public accessor expected by tests. */
    public List<BaseAbility> getAbilities() { return Collections.unmodifiableList(abilities); }

    /** Public accessor expected by tests. */
    public CharacterEquipment getEquipment() { return equipment; }

    /** Add one or more abilities to this character. */
    protected void addAbilities(final BaseAbility... toAdd) {
        Collections.addAll(abilities, toAdd);
    }

    /* turn flow helpers */

    /**
     * Format: "[HERO/ENEMY TURN] &lt;Name&gt; | &lt;AP&gt; | &lt;HP&gt; | &lt;Energy&gt;"
     * @return formatted string
     */
    public String getTurnInformation() {
        String type = isHero ? AppConfig.CHARACTER_TYPE_HERO : AppConfig.CHARACTER_TYPE_ENEMY;
        return String.format("[%s TURN] %s | %d | %d | %d",
                type, name, getActionPoints(), getHitPoints(), getEnergy());
    }

    /**
     * Choose up to {@link AppConfig#ACTIONS_PER_TURN} random abilities (repetition allowed).
     * @return queued abilities
     */
    protected List<BaseAbility> determineActions() {
        List<BaseAbility> queue = new ArrayList<>();
        if (abilities.isEmpty()) {
            return queue;
        }
        for (int i = 0; i < AppConfig.ACTIONS_PER_TURN; i++) {
            int idx = Randomizer.INSTANCE.getRandomValue(abilities.size() - 1);
            queue.add(abilities.get(idx));
        }
        return queue;
    }

    /**
     * @param targetEnemies true when damaging opponents; false when targeting allies (heals)
     */
    protected void executeActions(final boolean targetEnemies) {
        for (BaseAbility ability : determineActions()) {
            // affordability check
            if (ability.getActionPointCost() > getActionPoints()
                    || ability.getEnergyCost() > getEnergy()) {
                continue;
            }

            // base power
            int base;
            if (ability.isHeal()) {
                base = characterStats.getStat(com.dt180g.project.support.AppConfig.COMBAT_STAT_HEALING_POWER).getModifiedValue();
            } else if (ability.isMagic()) {
                base = characterStats.getStat(com.dt180g.project.support.AppConfig.COMBAT_STAT_MAGIC_POWER).getModifiedValue();
            } else {
                base = characterStats.getStat(com.dt180g.project.support.AppConfig.COMBAT_STAT_PHYSICAL_POWER).getModifiedValue();
            }
            if (ability.getAmountOfTargets() == AppConfig.ABILITY_SINGLE_TARGET) {
                base *= AppConfig.SINGLE_TARGET_ABILITY_MULTIPLIER;
            }

            boolean targetsEnemies = ability.isHeal() ? false : targetEnemies;

            AbilityInfo info = new AbilityInfo(
                    ability.toString(),
                    ability.getAmountOfTargets(),
                    base,
                    targetsEnemies,
                    ability.isMagic(),
                    ability.isHeal()
            );

            boolean performed = GameEngine.INSTANCE.characterAttack(info);
            if (performed) {
                characterStats.adjustActionPoints(-ability.getActionPointCost());
                characterStats.adjustEnergy(-ability.getEnergyCost());
            }
        }
    }

    /* combat interaction*/

    /**
     * Register incoming damage; apply mitigation from Defense Rate and (for physical) armor.
     * @param baseDamage incoming damage before mitigation
     * @param isMagic true if magical (armor does not apply)
     * @return list [mitigated, actual]
     */
    public List<Integer> registerDamage(final int baseDamage, final boolean isMagic) {
        int defense = characterStats.getStat(AppConfig.TRAIT_DEFENSE_RATE).getModifiedValue();
        int armor = isMagic ? 0 : equipment.getTotalArmorProtection();

        int mitigated = Math.min(baseDamage, Math.max(0, defense + armor));
        int actual = Math.max(0, baseDamage - mitigated);

        characterStats.adjustHitPoints(-actual);
        return List.of(mitigated, actual);
    }

    /**
     * Register healing (negative value increases HP as dynamic modifier).
     * @param amount negative to heal, positive would reduce (not used)
     * @return resulting HP
     */
    public int registerHealing(final int amount) {
        characterStats.adjustHitPoints(amount);
        return getHitPoints();
    }

    /** Replenish a small amount of AP and Energy between rounds. */
    public void roundReset() {
        characterStats.adjustActionPoints(AppConfig.ROUND_RESET_AP);
        characterStats.adjustEnergy(AppConfig.ROUND_RESET_ENERGY);
    }

    /** Reset AP/HP/Energy fully between dungeon levels (heroes). */
    public void resetPoolsToBase() {
        int apDelta = characterStats.getStat(AppConfig.COMBAT_STAT_ACTION_POINTS).getBaseValue() - getActionPoints();
        int hpDelta = characterStats.getStat(AppConfig.TRAIT_VITALITY).getBaseValue() - getHitPoints();
        int enDelta = characterStats.getStat(AppConfig.TRAIT_ENERGY).getBaseValue() - getEnergy();
        characterStats.adjustActionPoints(apDelta);
        characterStats.adjustHitPoints(hpDelta);
        characterStats.adjustEnergy(enDelta);
    }

    /** stats table then equipment list. */
    @Override
    public String toString() {
        String statsStr = characterStats.toString();
        String eqStr = equipment.toString();
        return eqStr.isEmpty() ? statsStr : statsStr + System.lineSeparator() + eqStr;
    }

    /* to be implemented by subclasses */


    public abstract void doTurn();


    protected void logTurnStart() {
        ActivityLogger.INSTANCE.logRoundInfo(getTurnInformation());
    }
}
