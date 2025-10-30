package com.dt180g.project.gear;

import com.dt180g.project.stats.Attribute;
import com.dt180g.project.stats.BaseStat;
import com.dt180g.project.stats.StatsManager;
import com.dt180g.project.support.AppConfig;
import com.dt180g.project.support.Randomizer;

import java.util.Map;

/**
 * Concrete weapon with damage/wield info and a random attribute bonus.
 * @author Muntaser Ibrahim
 */
public class Weapon extends BaseGear {
    private final String wield;
    private final int damage;
    private final int speed;
    private final BaseStat statBonus;

    /**
     * Construct weapon from JSON details.
     * Keys used: type, name, wield, damage, speed (optional), restriction
     * @param details map of weapon properties
     */
    public Weapon(final Map<String, String> details) {
        super(details);
        this.wield = details.get("wield");
        this.damage = Integer.parseInt(details.getOrDefault("damage", "0"));
        this.speed = Integer.parseInt(details.getOrDefault("speed", "0"));

        String attrName = StatsManager.INSTANCE.getRandomAttributeName();
        int value = Randomizer.INSTANCE.getRandomValue(1, AppConfig.WEAPON_ATTRIBUTE_VALUE_UPPER_BOUND);
        this.statBonus = new Attribute(attrName, value);
    }

    /** @return weapon damage. */
    public int getDamage() { return damage; }

    /** @return wield string, e.g., "Two Handed Melee". */
    public String getWield() { return wield; }

    /** @return true if the weapon is two-handed. */
    public boolean isTwoHanded() { return wield != null && wield.startsWith("Two Handed"); }

    /** @return the random attribute bonus assigned to this weapon. */
    public BaseStat getStat() { return statBonus; }

    @Override
    public String toString() {
        return String.format("%s of %s", getName(), statBonus.getStatName());
    }
}
