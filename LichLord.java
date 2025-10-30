package com.dt180g.project.characters.enemies;

import com.dt180g.project.abilities.ElementalBlast;
import com.dt180g.project.abilities.ElementalBolt;
import com.dt180g.project.abilities.FocusedHeal;
import com.dt180g.project.abilities.HeavyAttack;
import com.dt180g.project.abilities.WeaponAttack;
import com.dt180g.project.abilities.Whirlwind;
import com.dt180g.project.characters.CharacterStats;
import com.dt180g.project.support.AppConfig;

/** Enemy Boss: Lich Lord.
 * @author Muntaser Ibrahim
 * */
public final class LichLord extends BaseEnemy {

    public LichLord() {
        super(AppConfig.ENEMY_LICH_LORD, new CharacterStats(AppConfig.ATTRIBUTE_VALUES_LICH_LORD));

        // Boss abilities
        addAbilities(
                new WeaponAttack(),
                new HeavyAttack(),
                new Whirlwind(),
                new FocusedHeal(),
                new ElementalBolt(AppConfig.ELEMENT_FIRE),
                new ElementalBlast(AppConfig.ELEMENT_FIRE)
        );

        // boost via static modifier on Vitality
        int currentHP = getHitPoints();
        getCharacterStats().adjustStatic(AppConfig.TRAIT_VITALITY, currentHP * AppConfig.BOSS_HEALTH_MULTIPLIER);
    }

    @Override
    protected java.util.List<String> getAllowedWeaponTypes() {
        return java.util.List.of(AppConfig.WEAPON_AXE, AppConfig.WEAPON_SWORD, AppConfig.WEAPON_SHIELD);
    }
}

