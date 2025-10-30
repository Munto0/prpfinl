package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/** Basic physical attack using currently equipped weapon.
 * @author Muntaser Ibrahim
 * */
public final class WeaponAttack extends BaseAbility {
    public WeaponAttack() {
        super(AppConfig.ABILITY_WEAPON_ATTACK,
                AppConfig.LOWEST_AP_COST, 0,
                AppConfig.ABILITY_SINGLE_TARGET,
                false, false, null);
    }
}
