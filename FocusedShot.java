package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/** Accurate ranged shot against a single target.
 * @author Muntaser Ibrahim
 * */
public final class FocusedShot extends BaseAbility {
    public FocusedShot() {
        super(
                AppConfig.ABILITY_FOCUSED_SHOT,
                AppConfig.MEDIUM_AP_COST,
                AppConfig.LOW_ENERGY_COST,
                AppConfig.ABILITY_SINGLE_TARGET,
                false,
                false,
                null
        );
    }
}
