package com.dt180g.project.gear;

import com.dt180g.project.stats.BaseStat;
import com.dt180g.project.stats.StatsManager;
import com.dt180g.project.stats.Trait;
import com.dt180g.project.support.AppConfig;
import com.dt180g.project.support.Randomizer;

import java.util.Map;

/**
 * Concrete armor piece with protection/material/weight and a random trait bonus.
 */
public class Armor extends BaseGear {
    private final String material;
    private final int protection;
    private final int weight;
    private final BaseStat statBonus;

    /**
     * Construct armor from JSON details.
     * Keys used: type, name, material, protection, weight, restriction
     * @param details map of armor properties
     */
    public Armor(final Map<String, String> details) {
        super(details);
        this.material = details.get("material");
        this.protection = Integer.parseInt(details.getOrDefault("protection", "0"));
        this.weight = Integer.parseInt(details.getOrDefault("weight", "0"));

        String traitName = StatsManager.INSTANCE.getRandomTraitName();
        int value = Randomizer.INSTANCE.getRandomValue(1, AppConfig.ARMOR_STAT_VALUE_UPPER_BOUND);
        this.statBonus = new Trait(traitName, value);
    }

    /** @return armor material. */
    public String getMaterial() { return material; }

    /** @return protection value. */
    public int getProtection() { return protection; }

    /** @return weight value. */
    public int getWeight() { return weight; }

    /** @return the random trait bonus assigned to this armor. */
    public BaseStat getStat() { return statBonus; }

    @Override
    public String toString() {
        return String.format("%s of %s", getName(), statBonus.getStatName());
    }
}
