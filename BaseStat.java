package com.dt180g.project.stats;

/**
 * Base type for all stats in the game.
 * <p>
 * Each stat has an immutable {@code baseValue} and two modifiers:
 * a short-lived {@code dynamicModifier} (used for HP/AP/Energy changes during combat)
 * and a persistent {@code staticModifier} (used for gear bonuses, boss bonuses, etc).
 *
 * <p>String format used by {@code CharacterStats.toString()}:
 * {@code "STAT NAME | MODIFIED VALUE | TOTAL MODIFIER"}.
 *
 * @author Muntaser Ibrahim
 */
public abstract class BaseStat {
    private final String statName;
    private final int baseValue;
    private int dynamicModifier;
    private int staticModifier;

    /**
     * @param statName  display name of the stat
     * @param baseValue immutable base value of the stat
     */
    protected BaseStat(final String statName, final int baseValue) {
        this.statName = statName;
        this.baseValue = baseValue;
        this.dynamicModifier = 0;
        this.staticModifier = 0;
    }

    /** @return the stat's display name. */
    public String getStatName() { return statName; }

    /** @return the immutable base value. */
    public int getBaseValue() { return baseValue; }

    /** Adjust the dynamic modifier by the provided amount (positive or negative). */
    public void adjustDynamic(final int amount) { dynamicModifier += amount; }

    /** Adjust the static modifier by the provided amount (positive or negative). */
    public void adjustStatic(final int amount) { staticModifier += amount; }

    /* Aliases used by unit tests */

    /** Test alias for {@link #adjustStatic(int)}. */
    public void adjustStaticModifier(final int amount) { adjustStatic(amount); }

    /** Test alias for {@link #adjustDynamic(int)}. */
    public void adjustDynamicModifier(final int amount) { adjustDynamic(amount); }

    /** Reset dynamic modifier to zero (used when pools are restored). */
    public void resetDynamicModifier() { dynamicModifier = 0; }

    /** @return current dynamic modifier value. */
    public int getDynamicModifier() { return dynamicModifier; }

    /** @return current static modifier value. */
    public int getStaticModifier() { return staticModifier; }

    /** @return sum of dynamic and static modifiers. */
    public int getTotalModifier() { return dynamicModifier + staticModifier; }

    /** @return base + dynamic + static. */
    public int getModifiedValue() { return baseValue + getTotalModifier(); }

    /**
     * Example: {@code "Strength | 15 | +5"}.
     * @return "STAT NAME | MODIFIED VALUE | TOTAL MODIFIER"
     */
    @Override
    public String toString() {
        return String.format("%s | %d | %+d", statName, getModifiedValue(), getTotalModifier());
    }

}
