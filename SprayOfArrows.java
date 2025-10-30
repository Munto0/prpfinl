package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/** Volley of arrows striking multiple enemies.
 * @author Muntaser Ibrahim
 * */
public final class SprayOfArrows extends BaseAbility {
    public SprayOfArrows() {
        super(AppConfig.ABILITY_SPRAY_OF_ARROWS,
                AppConfig.HIGHEST_AP_COST, AppConfig.HIGH_ENERGY_COST,
                AppConfig.ABILITY_GROUP_TARGET,
                false, false, null);
    }
}
