package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/** Group elemental spell..
 * @author Muntaser Ibrahim
 * */
public final class ElementalBlast extends BaseAbility {
    public ElementalBlast(final String element) {
        super(element + " " + AppConfig.ABILITY_ELEMENTAL_BLAST,
                AppConfig.HIGHEST_AP_COST, AppConfig.HIGH_ENERGY_COST,
                AppConfig.ABILITY_GROUP_TARGET,
                true, false, AppConfig.MAGICAL_PHRASE_1);
    }
}
