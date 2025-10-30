package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/** Single-target elemental spell.
 * @author Muntaser Ibrahim
 * */
public final class ElementalBolt extends BaseAbility {
    public ElementalBolt(final String element) {
        super(element + " " + AppConfig.ABILITY_ELEMENTAL_BOLT,
                AppConfig.MEDIUM_AP_COST, AppConfig.LOW_ENERGY_COST,
                AppConfig.ABILITY_SINGLE_TARGET,
                true, false, AppConfig.MAGICAL_PHRASE_2);
    }
}
