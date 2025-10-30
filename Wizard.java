package com.dt180g.project.characters.heroes;

import com.dt180g.project.abilities.ElementalBlast;
import com.dt180g.project.abilities.ElementalBolt;
import com.dt180g.project.support.AppConfig;

/** Wizard hero: casts elemental bolts and blasts.
 * @author Muntaser Ibrahim
 * */
public final class Wizard extends BaseHero {
    public Wizard(final String firstName) {
        super(firstName, AppConfig.HERO_WIZARD, AppConfig.ATTRIBUTE_VALUES_WIZARD_HERO);

        // 3 bolts + 3 blasts = 6 spells; plus BaseHero adds WeaponAttack (total 7 abilities available)
        addHeroAbilities(
                new ElementalBolt(AppConfig.ELEMENT_FIRE),
                new ElementalBlast(AppConfig.ELEMENT_FIRE),
                new ElementalBolt(AppConfig.ELEMENT_ICE),
                new ElementalBlast(AppConfig.ELEMENT_ICE),
                new ElementalBolt(AppConfig.ELEMENT_AIR),
                new ElementalBlast(AppConfig.ELEMENT_AIR)
        );
    }
}

