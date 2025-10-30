package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/** Heavy single-target melee strike.
 * @author Muntaser Ibrahim
 * */
public final class HeavyAttack extends BaseAbility {
    public HeavyAttack() {
        super(AppConfig.ABILITY_HEAVY_ATTACK,
                AppConfig.MEDIUM_AP_COST, AppConfig.LOW_ENERGY_COST,
                AppConfig.ABILITY_SINGLE_TARGET,
                false, false, null);
    }
}
