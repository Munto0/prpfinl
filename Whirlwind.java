package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/** Spin attack hitting a group of enemies.
 * @author Muntaser Ibrahim
 * */
public final class Whirlwind extends BaseAbility {
    public Whirlwind() {
        super(AppConfig.ABILITY_WHIRLWIND,
                AppConfig.HIGHEST_AP_COST, AppConfig.HIGH_ENERGY_COST,
                AppConfig.ABILITY_GROUP_TARGET,
                false, false, null);
    }
}
