package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/** Single-target heal.
 * @author Muntaser Ibrahim
 * */
public final class FocusedHeal extends BaseAbility {
    public FocusedHeal() {
        super(AppConfig.ABILITY_FOCUSED_HEAL,
                AppConfig.MEDIUM_AP_COST, AppConfig.LOW_ENERGY_COST,
                AppConfig.ABILITY_SINGLE_TARGET,
                true, true, AppConfig.MAGICAL_PHRASE_4);
    }
}
