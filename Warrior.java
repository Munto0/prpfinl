package com.dt180g.project.characters.heroes;

import com.dt180g.project.abilities.HeavyAttack;
import com.dt180g.project.abilities.Whirlwind;
import com.dt180g.project.support.AppConfig;

/** Warrior hero: excels in strong melee attacks.
 * @author Muntaser Ibrahim
 * */
public final class Warrior extends BaseHero {
    public Warrior(final String firstName) {
        super(firstName, AppConfig.HERO_WARRIOR, AppConfig.ATTRIBUTE_VALUES_WARRIOR_HERO);
        addHeroAbilities(new HeavyAttack(), new Whirlwind());
    }
}
