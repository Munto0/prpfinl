package com.dt180g.project.stats;

import com.dt180g.project.support.AppConfig;

/**
 * Combat stat that derives its base from an Attribute and the Attack Rate trait.
 * <p>
 * Base value = round( (attackRate.modified * M) + (attribute.modified * M) ),
 * where M = {@link AppConfig#COMBAT_STAT_MULTIPLIER}.
 * <p>
 * The final modified value = computed base + this stat's own modifiers.
 * @author Muntaser Ibrahim
 */
public class CombatStat extends BaseStat {
    private final BaseStat attackRateReliance;
    private final BaseStat attributeReliance;

    /**
     * @param name        display name of the combat stat
     * @param attribute   attribute the combat stat depends on
     * @param attackRate  Attack Rate trait the combat stat depends on
     */
    public CombatStat(final String name, final BaseStat attribute, final BaseStat attackRate) {
        super(name, 0); // Derived dynamically from dependencies.
        this.attributeReliance = attribute;
        this.attackRateReliance = attackRate;
    }

    /** @return rounded derived base value from dependencies. */
    @Override
    public int getBaseValue() {
        double m = AppConfig.COMBAT_STAT_MULTIPLIER;
        double derived = (attackRateReliance.getModifiedValue() * m)
                + (attributeReliance.getModifiedValue() * m);
        return (int) Math.round(derived);
    }

    /** Use the dynamically computed base plus own modifiers. */
    @Override
    public int getModifiedValue() {
        return getBaseValue() + getTotalModifier();
    }

}
