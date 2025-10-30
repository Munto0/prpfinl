package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/** Group heal.
 * @author Muntaser Ibrahim
 * */
public final class GroupHeal extends BaseAbility {
    public GroupHeal() {
        super(AppConfig.ABILITY_GROUP_HEAL,
                AppConfig.HIGHEST_AP_COST, AppConfig.HIGH_ENERGY_COST,
                AppConfig.ABILITY_GROUP_TARGET,
                true, true, AppConfig.MAGICAL_PHRASE_3);
    }
}
